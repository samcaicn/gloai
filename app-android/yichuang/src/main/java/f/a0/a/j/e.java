package f.a0.a.j;

import androidx.annotation.NonNull;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.download.PluginDownloadBean;
import com.volcengine.zeus.plugin.Plugin;
import com.volcengine.zeus.plugin.PluginManager;
import f.a0.a.z.o;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e {
    public static PluginDownloadBean a(@NonNull JSONObject jSONObject) {
        PluginDownloadBean pluginDownloadBean = new PluginDownloadBean();
        pluginDownloadBean.mFollowId = jSONObject.optLong("id");
        pluginDownloadBean.mPackageName = jSONObject.optString("sdk_pkg");
        pluginDownloadBean.mMd5 = jSONObject.optString("md5");
        pluginDownloadBean.mUrl = jSONObject.optString(RtspHeaders.Values.URL);
        pluginDownloadBean.mFlag = jSONObject.optInt("flag", 2);
        pluginDownloadBean.mVersionCode = jSONObject.optInt("sdk_ver_code");
        pluginDownloadBean.mBackupUrlList = new LinkedList();
        JSONArray optJSONArray = jSONObject.optJSONArray("backup_urls");
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                pluginDownloadBean.mBackupUrlList.add(optJSONArray.getString(i2));
            }
        }
        return pluginDownloadBean;
    }

    public static JSONObject b(String str) {
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        JSONObject jSONObject = new JSONObject();
        if (plugin != null) {
            try {
                jSONObject.putOpt("sdk_pkg", plugin.mPkgName);
                jSONObject.putOpt("sdk_ver", Integer.valueOf(Math.max(plugin.getVersion(), plugin.getInternalVersionCode())));
                jSONObject.putOpt("api_ver", Integer.valueOf(plugin.getApiVersionCode()));
                jSONObject.putOpt("latest_md5", o.b().a.getString("LATEST_".concat(String.valueOf(plugin.mPkgName)), "0"));
                jSONObject.putOpt("min_sdk_ver", Integer.valueOf(plugin.mMinVersionCode));
                jSONObject.putOpt("max_sdk_ver", Integer.valueOf(plugin.mMaxVersionCode));
                jSONObject.putOpt("disabled_sdk_ver_list", new JSONArray((Collection) o.b().k(str)));
                Map<String, String> customTag = GlobalParam.getInstance().getCustomTag(str);
                if (customTag != null) {
                    jSONObject.putOpt("custom_tag", new JSONObject(customTag));
                }
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    public static void c(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.putOpt(str, obj);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
