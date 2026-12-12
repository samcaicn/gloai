package SVS.pdfinspector

import android.app.Application
import android.content.Context
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader

class InspectorApp : Application() {
    override fun onCreate() {
        super.onCreate()
        appContext = applicationContext
        PDFBoxResourceLoader.init(applicationContext)
    }

    companion object {
        @Volatile
        lateinit var appContext: Context
            private set
    }
}
