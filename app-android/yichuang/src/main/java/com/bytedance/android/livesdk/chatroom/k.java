package com.bytedance.android.livesdk.chatroom;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: SchemaParamHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0007\u001a(\u0010\u0007\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004H\u0007\u001a$\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004\u001a\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004\u001a,\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006\u001a$\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004H\u0002\u001a\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0002¨\u0006\u0013"}, d2 = {"addParamsToSchemaString", "", "schemaString", "params", "", "urlList", "", "addParamsToSchemaUrl", "addParamsToUrl", IHostAction.BUNDLE_URL, "getCommonValueMap", "getSchemaParams", "excludeList", "parseCommonInfoToUrl", "urlString", "removeQueryParameter", "Landroid/net/Uri;", "uri", "keys", "liveroom-api_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class k {
    public static final String a(String str, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "params");
        if (str == null) {
            return "";
        }
        Uri parse = Uri.parse(str);
        List b = s.b(new String[]{IHostAction.BUNDLE_URL, "fallback_url"});
        l.b(parse, "schemaUri");
        Uri.Builder buildUpon = a(parse, (List<String>) b).buildUpon();
        l.b(buildUpon, "result.buildUpon()");
        String queryParameter = parse.getQueryParameter(IHostAction.BUNDLE_URL);
        if (queryParameter == null) {
            queryParameter = "";
        }
        buildUpon.appendQueryParameter(IHostAction.BUNDLE_URL, c(queryParameter, map2));
        String queryParameter2 = parse.getQueryParameter("fallback_url");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(queryParameter2, CharSequence.class, "com.byted.broadcast.lite"))) {
            Uri parse2 = Uri.parse(queryParameter2);
            l.b(parse2, "fallbackUrlSchemaUri");
            Uri.Builder buildUpon2 = a(parse2, (List<String>) s.a(IHostAction.BUNDLE_URL)).buildUpon();
            l.b(buildUpon2, "fallbackUrlResult.buildUpon()");
            String queryParameter3 = parse2.getQueryParameter(IHostAction.BUNDLE_URL);
            buildUpon2.appendQueryParameter(IHostAction.BUNDLE_URL, c(queryParameter3 != null ? queryParameter3 : "", map2));
            buildUpon.appendQueryParameter("fallback_url", buildUpon2.toString());
        }
        String builder = buildUpon.toString();
        l.b(builder, "builder.toString()");
        return builder;
    }

    public static final String b(String str, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "params");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return "";
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
        }
        String uri = buildUpon.build().toString();
        l.b(uri, "uri.build().toString()");
        return uri;
    }

    private static final Uri a(Uri uri, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null) {
            return uri;
        }
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(queryParameterNames, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            if (!list2.contains((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"))) {
                collection.add(obj);
            }
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            clearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
        }
        Uri build = clearQuery.build();
        l.b(build, "newUri.build()");
        return build;
    }

    public static final Map<String, String> a() {
        n[] nVarArr = new n[3];
        IService a = com.bytedance.android.live.m.e.a(m.class);
        l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        nVarArr[0] = t.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom != null ? Long.valueOf(currentRoom.getId()) : null));
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom2 = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        nVarArr[1] = t.a("anchor_id", String.valueOf(currentRoom2 != null ? currentRoom2.getOwnerUserId() : null));
        nVarArr[2] = t.a("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
        return ak.a(nVarArr);
    }

    private static final String c(String str, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        Iterator<Map.Entry<String, String>> it = a().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
        }
        Iterator it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry2.getValue(), String.class, "com.byted.broadcast.lite"));
        }
        String builder = buildUpon.toString();
        l.b(builder, "urlBuilder.toString()");
        return builder;
    }
}
