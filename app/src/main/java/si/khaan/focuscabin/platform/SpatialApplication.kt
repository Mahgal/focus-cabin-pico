package si.khaan.focuscabin.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import si.khaan.focuscabin.mainApp

class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
