package SVS.pdfinspector

import android.app.Application
import android.content.Context
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import SVS.pdfinspector.update.UpdateManager

class InspectorApp : Application() {
    private val appScope = CoroutineScope(Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        appContext = applicationContext
        PDFBoxResourceLoader.init(applicationContext)
        onHotUpdateStart(this)
    }

    /**
     * 应用冷启动时的自动热更新闭环：
     *  1) 上次已下载好的待安装包 —— 若仍比当前版本新，且已授予「安装未知应用」权限，
     *     直接拉起系统安装器替换（固定签名，覆盖安装不丢数据）；权限未授予则保留标记，
     *     等用户下次进「检查更新」时引导授权。
     *  2) 没有待安装包 —— 后台限频（6h）静默检查并下载，存好后标记 pending，
     *     本次不打扰用户，下次启动再替换。
     * 任何异常都吞掉，绝不影响 PDF 主功能。
     */
    private fun onHotUpdateStart(context: Context) {
        appScope.launch {
            runCatching { UpdateManager.pendingInstall(context)?.let { pending ->
                if (UpdateManager.canInstall(context)) {
                    context.startActivity(UpdateManager.installIntent(context, pending.apk))
                }
            } }
            runCatching { UpdateManager.autoUpdateIfDue(context) }
        }
    }

    companion object {
        @Volatile
        lateinit var appContext: Context
            private set
    }
}
