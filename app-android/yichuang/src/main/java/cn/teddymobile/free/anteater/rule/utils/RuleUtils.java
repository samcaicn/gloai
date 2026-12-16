package cn.teddymobile.free.anteater.rule.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.telephony.OplusTelephonyManager;
import android.text.TextUtils;
import cn.teddymobile.free.anteater.resources.UriConstants;
import cn.teddymobile.free.anteater.rule.Rule;
import com.oplus.util.OplusLog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RuleUtils {
    public static final boolean DBG;
    public static final String TAG = "RuleUtils";
    private static final Uri URI_RULE;
    public static final boolean LOG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    public static final boolean LOG_DEBUG = SystemProperties.getBoolean("log.favorite.debug", false);

    static {
        DBG = LOG_PANIC || LOG_DEBUG;
        URI_RULE = new Uri.Builder().scheme(OplusTelephonyManager.BUNDLE_CONTENT).authority(UriConstants.AUTHORITY).path(UriConstants.PATH_RULE).build();
    }

    public static String queryRuleFromProvider(Context context) {
        long spend;
        boolean z;
        StringBuilder sb;
        long start = SystemClock.uptimeMillis();
        String result = null;
        Cursor cursor = null;
        try {
            try {
                String[] PROJECTION = {"data"};
                String[] whereArgs = {context.getPackageName()};
                ContentResolver contentResolver = context.getContentResolver();
                cursor = contentResolver.query(URI_RULE, PROJECTION, "package_name = ?", whereArgs, null);
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndex("data"));
                }
                if (cursor != null) {
                    cursor.close();
                }
                spend = SystemClock.uptimeMillis() - start;
                z = DBG;
                sb = new StringBuilder();
            } catch (Exception e) {
                OplusLog.w(DBG, TAG, e.getMessage());
                if (cursor != null) {
                    cursor.close();
                }
                spend = SystemClock.uptimeMillis() - start;
                z = DBG;
                sb = new StringBuilder();
            }
            OplusLog.i(z, TAG, sb.append("queryRuleFromProvider: spend=").append(spend).append("ms").toString());
            return result;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            long spend2 = SystemClock.uptimeMillis() - start;
            OplusLog.i(DBG, TAG, "queryRuleFromProvider: spend=" + spend2 + "ms");
            throw th;
        }
    }

    public static List<Rule> parseRule(String data) {
        long spend;
        boolean z;
        StringBuilder sb;
        List<Rule> ruleList = new ArrayList<>();
        if (!TextUtils.isEmpty(data)) {
            long start = SystemClock.uptimeMillis();
            try {
                try {
                    JSONArray ruleArray = new JSONArray(data);
                    for (int i = 0; i < ruleArray.length(); i++) {
                        JSONObject ruleObject = ruleArray.getJSONObject(i);
                        Rule rule = new Rule();
                        rule.loadFromJSON(ruleObject);
                        ruleList.add(rule);
                    }
                    spend = SystemClock.uptimeMillis() - start;
                    z = DBG;
                    sb = new StringBuilder();
                } catch (Exception e) {
                    OplusLog.w(DBG, TAG, e.getMessage());
                    spend = SystemClock.uptimeMillis() - start;
                    z = DBG;
                    sb = new StringBuilder();
                }
                OplusLog.i(z, TAG, sb.append("parseRule=").append(spend).append("ms").toString());
            } catch (Throwable th) {
                long spend2 = SystemClock.uptimeMillis() - start;
                OplusLog.i(DBG, TAG, "parseRule=" + spend2 + "ms");
                throw th;
            }
        }
        return ruleList;
    }
}
