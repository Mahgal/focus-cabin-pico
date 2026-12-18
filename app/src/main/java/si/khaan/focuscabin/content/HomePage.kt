package si.khaan.focuscabin.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.pico.spatial.ui.design.Button
import com.pico.spatial.ui.design.ButtonDefaults
import com.pico.spatial.ui.design.Checkbox
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.design.Text
import kotlinx.coroutines.delay

private val Ink = Color(0xFF17202A)
private val Panel = Color(0xFFF4F1EA)
private val Accent = Color(0xFF0E7C66)
private val Warm = Color(0xFFE8B04B)

@Composable
fun HomePage() {
    var tasks by remember {
        mutableStateOf(
            listOf(
                "写下今天最重要的一件事" to false,
                "专注 25 分钟，不看手机" to false,
                "休息时站起来活动一下" to false,
            )
        )
    }
    var secondsLeft by remember { mutableIntStateOf(25 * 60) }
    var running by remember { mutableStateOf(false) }
    var resting by remember { mutableStateOf(false) }
    var rounds by remember { mutableIntStateOf(0) }
    var breathing by remember { mutableStateOf(false) }
    var breathTick by remember { mutableIntStateOf(0) }

    LaunchedEffect(running) {
        while (running) {
            delay(1000)
            if (secondsLeft > 0) {
                secondsLeft -= 1
            } else {
                if (!resting) rounds += 1
                resting = !resting
                secondsLeft = if (resting) 5 * 60 else 25 * 60
            }
        }
    }
    LaunchedEffect(breathing) {
        while (breathing) {
            delay(1000)
            breathTick = (breathTick + 1) % 8
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(Ink).padding(28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Text("空间专注舱", style = PicoTheme.typography.headlineLarge, color = Color.White)
        Text("把今天的三件事、专注计时和呼吸放松，放在眼前同一面墙上。", style = PicoTheme.typography.bodyLarge, color = Color(0xFFC9D4DE))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            // Panel 1: today's three things
            Column(
                modifier = Modifier.weight(1f).background(Panel, RoundedCornerShape(20.dp)).padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text("今日三件事", style = PicoTheme.typography.titleLarge, color = Ink)
                tasks.forEachIndexed { index, (label, done) ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = done,
                            onCheckedChange = { checked ->
                                tasks = tasks.mapIndexed { i, item ->
                                    if (i == index) item.first to checked else item
                                }
                            },
                        )
                        Text(label, style = PicoTheme.typography.bodyLarge, color = Ink)
                    }
                }
                val doneCount = tasks.count { it.second }
                Text("已完成 $doneCount / ${tasks.size}", style = PicoTheme.typography.bodyMedium, color = Accent)
                Button(
                    onClick = { tasks = tasks.map { it.first to false } },
                    size = ButtonDefaults.Regular,
                ) { Text("重置清单") }
            }

            // Panel 2: focus timer
            Column(
                modifier = Modifier.weight(1f).background(Panel, RoundedCornerShape(20.dp)).padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text(if (resting) "休息一下" else "专注计时", style = PicoTheme.typography.titleLarge, color = Ink)
                val mm = secondsLeft / 60
                val ss = secondsLeft % 60
                Text(
                    "%02d:%02d".format(mm, ss),
                    style = PicoTheme.typography.headlineLarge,
                    color = if (resting) Warm else Accent,
                )
                Text("已完成专注轮次：$rounds", style = PicoTheme.typography.bodyMedium, color = Ink)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = { running = !running },
                        size = ButtonDefaults.Regular,
                    ) { Text(if (running) "暂停" else "开始") }
                    Button(
                        onClick = {
                            running = false
                            resting = false
                            secondsLeft = 25 * 60
                        },
                        size = ButtonDefaults.Regular,
                    ) { Text("重置") }
                }
                Button(
                    onClick = {
                        resting = false
                        secondsLeft = 5 * 60
                    },
                    size = ButtonDefaults.Regular,
                ) { Text("快速体验 5 分钟") }
            }

            // Panel 3: breathing
            Column(
                modifier = Modifier.weight(1f).background(Panel, RoundedCornerShape(20.dp)).padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text("呼吸放松", style = PicoTheme.typography.titleLarge, color = Ink)
                val inhaling = breathTick < 4
                val phaseSecond = if (inhaling) breathTick + 1 else breathTick - 3
                Box(
                    modifier = Modifier
                        .size(if (breathing && inhaling) 150.dp else 110.dp)
                        .background(if (inhaling) Accent else Warm, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        if (!breathing) "准备" else if (inhaling) "吸气" else "呼气",
                        style = PicoTheme.typography.titleMedium,
                        color = Color.White,
                    )
                }
                Text(
                    if (breathing) "第 $phaseSecond 秒 · 4 秒吸气，4 秒呼气" else "跟着圆圈，慢慢呼吸",
                    style = PicoTheme.typography.bodyMedium,
                    color = Ink,
                )
                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = {
                        breathing = !breathing
                        breathTick = 0
                    },
                    size = ButtonDefaults.Regular,
                ) { Text(if (breathing) "停止" else "开始呼吸") }
            }
        }

        Text(
            "无需账号 · 无需联网 · 所有操作都在本机完成",
            style = PicoTheme.typography.bodyMedium,
            color = Color(0xFF93A5B5),
        )
    }
}
