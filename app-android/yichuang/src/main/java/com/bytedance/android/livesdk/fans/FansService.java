package com.bytedance.android.livesdk.fans;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.c_;
import com.bytedance.android.livesdk.config.FansClubLynxUrlConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.eb;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdk.utils.bg;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FansService implements com.bytedance.android.live.c_.a {
    public static final String FAN_RANK_LIST_REQUEST = "rank_list_anima";
    private static final String TAG = "FansService";
    private static String sFansClubRequestPage = "";
    private Context mContext;
    private LiveDialogFragment mFansClubDialogFragment;

    public FansService() {
        e.a((Class<FansService>) com.bytedance.android.live.c_.a.class, this);
    }

    public void setLiveContext(Context context) {
        this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public void showJoinFansDialog(Context context, Room room, String str, String str2, boolean z, Map<String, String> map) {
        showCommonDialog((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), room, str, str2, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showFansEntranceDialogForDH(android.content.Context r18, java.lang.String r19, long r20, java.lang.String r22, boolean r23, boolean r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.util.Map<java.lang.String, java.lang.String> r28) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.fans.FansService.showFansEntranceDialogForDH(android.content.Context, java.lang.String, long, java.lang.String, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.util.Map):void");
    }

    public void showFansEntranceDialogForXT(Context context, String str, long j, String str2, boolean z, boolean z2, int i, String str3, long j2, boolean z3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Uri.Builder appendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("fans_status", String.valueOf(i)).appendQueryParameter("nickname", str3).appendQueryParameter("fans_count", String.valueOf(j2));
        String str11 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("is_fans", z3 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE).appendQueryParameter("fans_name", str4).appendQueryParameter("anchor_avatar", str5).appendQueryParameter("enter_from_merge", str6).appendQueryParameter("enter_method", str7).appendQueryParameter(DefaultLivePlayerActivity.LOG_PB, str8).appendQueryParameter("request_id", str9).appendQueryParameter("action_type", str10);
        if (!allowGift()) {
            str11 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        showFansEntranceDialogInner(context2, z2, i, z3, appendQueryParameter2.appendQueryParameter("allow_gift", str11).build().toString(), j, str2, z, false, null, null, null);
    }

    public void showFansReviewDialog(Context context, String str, boolean z, boolean z2, boolean z3, int i, String str2, String str3) {
        int i2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String builder = Uri.parse(str).buildUpon().appendQueryParameter("notice_type", String.valueOf(i)).appendQueryParameter("fans_name", str2).appendQueryParameter("reason", str3).toString();
        int i3 = (int) (r9.widthPixels / ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics().density);
        if (z2) {
            i2 = (i3 * 320) / 375;
        } else {
            i2 = 320;
            i3 = 375;
        }
        LiveDialogFragment liveDialogFragment = this.mFansClubDialogFragment;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            this.mFansClubDialogFragment.dismissAllowingStateLoss();
            this.mFansClubDialogFragment = null;
        }
        if (z) {
            this.mFansClubDialogFragment = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(builder).c(i3).d(i2).a(8, 8, 8, 8).g(17).e(z2 ? 0 : 8).b(!z2).d(!z2).e(z3).h(ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent")).a();
        } else {
            this.mFansClubDialogFragment = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(builder).c(i3).d(i2).a(8, 8, z2 ? 0 : 8, z2 ? 0 : 8).g(z2 ? 80 : 8388613).b(!z2).e(z2 ? 0 : 8).e(z3).a();
        }
        if (this.mFansClubDialogFragment != null) {
            LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) this.mFansClubDialogFragment);
        }
    }

    private void showFansEntranceDialogInner(Context context, boolean z, int i, boolean z2, String str, long j, String str2, boolean z3, boolean z4, String str3, String str4, String str5) {
        String str6;
        String str7;
        boolean z5;
        boolean z6;
        boolean z7;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            context2 = this.mContext;
        }
        Context context3 = context2;
        if (context3 == null || j == 0 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || TTLiveSDKContext.getHostService() == null || TTLiveSDKContext.getHostService().g() == null) {
            com.bytedance.android.live.core.b_.a.b(TAG, "show fans dialog params error!");
            return;
        }
        boolean z8 = false;
        if (z4) {
            String queryParameter = Uri.parse(str).getQueryParameter("live_ad");
            a processLynxUrl = processLynxUrl(z, z2, j, str2, str3, str4, str5);
            boolean z9 = processLynxUrl.c;
            if (str5 == null || !str5.equals(FAN_RANK_LIST_REQUEST)) {
                z8 = z9;
                z7 = false;
            } else {
                z7 = true;
            }
            if (z8) {
                String str8 = processLynxUrl.b;
                String str9 = processLynxUrl.a;
                if (!TextUtils.isEmpty(queryParameter)) {
                    str9 = Uri.parse(str9).buildUpon().appendQueryParameter("live_ad", queryParameter).toString();
                    str8 = processFallbackUrlWithAd(str8, queryParameter);
                }
                str6 = str9;
                z6 = z7;
                str7 = str8;
            } else {
                str6 = str;
                z6 = z7;
                str7 = null;
            }
            z5 = z8;
        } else {
            str6 = str;
            str7 = null;
            z5 = false;
            z6 = false;
        }
        showDialogFragment(context3, z3, z, i, z2, z5, str6, str7, z6);
    }

    private String processFallbackUrlWithAd(String str, String str2) {
        Uri parse = Uri.parse(str);
        String queryParameter = parse.getQueryParameter(IHostAction.BUNDLE_URL);
        if (TextUtils.isEmpty(queryParameter)) {
            return str;
        }
        return removeUriParameter(parse, IHostAction.BUNDLE_URL).appendQueryParameter(IHostAction.BUNDLE_URL, Uri.parse(queryParameter).buildUpon().appendQueryParameter("live_ad", str2).toString()).toString();
    }

    private a processLynxUrl(boolean z, boolean z2, long j, String str, String str2, String str3, String str4) {
        if (z) {
            return processAnchorLynxUrl(j, str, str2, str3, str4);
        }
        return processAudienceLynxUrl(z2, j, str, str2, str3, str4);
    }

    private a processAnchorLynxUrl(long j, String str, String str2, String str3, String str4) {
        FansClubLynxUrlConfig fansClubLynxUrlConfig = (FansClubLynxUrlConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.FANS_CLUB_LYNX_URL_GROUP.getValue(), FansClubLynxUrlConfig.class, "com.byted.broadcast.lite");
        a aVar = new a();
        if (fansClubLynxUrlConfig.getF()) {
            String g = fansClubLynxUrlConfig.getG();
            if (!TextUtils.isEmpty(g)) {
                Uri parse = Uri.parse(g);
                if (parse == null || TextUtils.isEmpty(parse.getQueryParameter(IHostAction.BUNDLE_URL)) || TextUtils.isEmpty(parse.getQueryParameter("fallback_url"))) {
                    aVar.c = false;
                } else {
                    a lynxInfoWithAppendParams = getLynxInfoWithAppendParams(parse, false, j, str, str2, str3, str4);
                    aVar.b = lynxInfoWithAppendParams.b;
                    aVar.a = lynxInfoWithAppendParams.a;
                    aVar.c = true;
                }
            }
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.android.livesdk.fans.FansService$1] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v8 */
    private a processAudienceLynxUrl(boolean z, long j, String str, String str2, String str3, String str4) {
        boolean z2;
        FansClubLynxUrlConfig fansClubLynxUrlConfig = (FansClubLynxUrlConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.FANS_CLUB_LYNX_URL_GROUP.getValue(), FansClubLynxUrlConfig.class, "com.byted.broadcast.lite");
        String str5 = 0;
        a aVar = new a();
        if (fansClubLynxUrlConfig.getA()) {
            if (!z) {
                String b = fansClubLynxUrlConfig.getB();
                boolean isEmpty = TextUtils.isEmpty(b);
                String str6 = isEmpty ? null : b;
                z2 = !isEmpty;
                str5 = str6;
            } else {
                String c = fansClubLynxUrlConfig.getC();
                if (TextUtils.isEmpty(c)) {
                    z2 = false;
                } else {
                    str5 = c;
                    z2 = true;
                }
            }
            if (z2) {
                Uri parse = Uri.parse(str5);
                if (parse == null || TextUtils.isEmpty(parse.getQueryParameter(IHostAction.BUNDLE_URL)) || TextUtils.isEmpty(parse.getQueryParameter("fallback_url"))) {
                    aVar.c = false;
                } else {
                    a lynxInfoWithAppendParams = getLynxInfoWithAppendParams(parse, z, j, str, str2, str3, str4);
                    aVar.a = lynxInfoWithAppendParams.a;
                    aVar.b = lynxInfoWithAppendParams.b;
                    aVar.c = true;
                }
            }
        }
        return aVar;
    }

    private a getLynxInfoWithAppendParams(Uri uri, boolean z, long j, String str, String str2, String str3, String str4) {
        a aVar = new a();
        aVar.a = getUrlWithParams(uri.getQueryParameter(IHostAction.BUNDLE_URL), uri, z, j, str, str2, str3, str4);
        String queryParameter = uri.getQueryParameter("fallback_url");
        if (!TextUtils.isEmpty(queryParameter)) {
            String urlWithParams = getUrlWithParams(Uri.parse(queryParameter).getQueryParameter(IHostAction.BUNDLE_URL), uri, z, j, str, str2, str3, str4);
            if (!TextUtils.isEmpty(urlWithParams)) {
                Uri.Builder removeUriParameter = removeUriParameter(Uri.parse(queryParameter), IHostAction.BUNDLE_URL);
                removeUriParameter.appendQueryParameter(IHostAction.BUNDLE_URL, urlWithParams).build();
                aVar.b = removeUriParameter.toString();
                return aVar;
            }
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getUrlWithParams(java.lang.String r18, android.net.Uri r19, boolean r20, long r21, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.fans.FansService.getUrlWithParams(java.lang.String, android.net.Uri, boolean, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    private String getSecAnchorId() {
        User owner;
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        return (currentRoom == null || (owner = currentRoom.getOwner()) == null) ? "" : owner.getId();
    }

    private Uri.Builder removeUriParameter(Uri uri, String str) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        Iterator<String> it = queryParameterNames.iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (!str2.equals(str)) {
                clearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        return clearQuery;
    }

    private void showDialogFragment(Context context, boolean z, boolean z2, int i, boolean z3, boolean z4, String str, String str2, boolean z5) {
        i buildWebDialog;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        DisplayMetrics displayMetrics = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics();
        int i2 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int i3 = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (z) {
            i3 = 440;
        } else {
            i2 = UIUtils.px2dip(context2, bs.a(context2));
        }
        LiveDialogFragment liveDialogFragment = this.mFansClubDialogFragment;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            this.mFansClubDialogFragment.dismissAllowingStateLoss();
            this.mFansClubDialogFragment = null;
        }
        int c = bg.c(Uri.parse(str).getQueryParameter("pull_down_height"));
        if (z4) {
            buildWebDialog = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildLynxDialog(str, str2, (JSONObject) null);
        } else {
            buildWebDialog = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(str);
        }
        i h = buildWebDialog.c(i2).d(i3).a(8, 8, z ? 0 : 8, z ? 0 : 8).b(!z).e(0).e(false).g(z ? 80 : 8388613).h(0);
        if (z4) {
            h = h.a(85);
        }
        if (c != 0) {
            h = h.k(c);
        }
        if (z5) {
            h = h.a(70);
        }
        this.mFansClubDialogFragment = h.a();
        if (ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            c.a().b();
            LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) this.mFansClubDialogFragment);
            this.mFansClubDialogFragment.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.fans.FansService.1
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    c.a().c();
                    FansService.this.mFansClubDialogFragment = null;
                }
            });
        }
    }

    public void insertFakeFanClubPushMessage(long j, String str, String str2) {
        eb a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(j, null, "", 5, str, "#FF8533", "7", "");
        a2.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_fans_push, "drawable", "ttlive_ic_live_fans_push"));
        if (!TextUtils.isEmpty(str2)) {
            a2.f(str2);
        }
        ba.a().a(a2, true);
    }

    public void showFansClubPage(Context context, String str, long j, long j2, boolean z, boolean z2, String str2, String str3, String str4) {
        int e;
        int i;
        int c = bg.c(Uri.parse(str).getQueryParameter("height"));
        if (c <= 0) {
            c = 440;
        }
        if (z2) {
            e = c;
            i = (int) an.e(an.b());
        } else {
            e = (int) an.e(an.a());
            i = e;
        }
        String videoId = getVideoId();
        com.bytedance.android.live.base.d.b bVar = com.bytedance.android.live.base.d.b.a;
        com.bytedance.android.live.base.d.a b = com.bytedance.android.live.base.d.b.b();
        String str5 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        if (b != null) {
            com.bytedance.android.live.base.d.b bVar2 = com.bytedance.android.live.base.d.b.a;
            if (com.bytedance.android.live.base.d.b.b().a()) {
                str5 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
            }
        }
        String urlWithCommonParam = getUrlWithCommonParam(str, str5, videoId, ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom(), "click", str2, null);
        int c2 = bg.c(Uri.parse(urlWithCommonParam).getQueryParameter("pull_down_height"));
        i g = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(urlWithCommonParam).c(i).d(e).a(8, 8, z2 ? 0 : 8, z2 ? 0 : 8).b(!z2).e(z2 ? 0 : 8).e(false).g(z2 ? 80 : 8388613);
        if (c2 != 0) {
            g = g.k(c2);
        }
        d a2 = g.a();
        if (ZeusTransformUtils.instanceOf(this.mContext, FragmentActivity.class)) {
            LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(this.mContext, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) a2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void showCommonDialog(android.content.Context r19, com.bytedance.android.livesdkapi.depend.model.live.Room r20, java.lang.String r21, java.lang.String r22, java.util.Map<java.lang.String, java.lang.String> r23) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.fans.FansService.showCommonDialog(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String, java.lang.String, java.util.Map):void");
    }

    private String getUrlWithCommonParam(String str, String str2, String str3, Room room, String str4, String str5, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        UrlBuilder urlBuilder = new UrlBuilder(str);
        urlBuilder.addParam("hide_nickname", str2);
        urlBuilder.addParam("video_id", str3);
        addBaseParams(urlBuilder, room, str4, str5, map2);
        return urlBuilder.build();
    }

    private void showXTDialog(Context context, Room room, String str, String str2, boolean z) {
        List urls;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        UrlBuilder urlBuilder = new UrlBuilder((String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_FAIL_DIALOG_URL.getValue(), String.class, "com.byted.broadcast.lite"));
        addBaseParams(urlBuilder, room, str, str2, null);
        ImageModel avatarThumb = room != null ? room.getOwner().getAvatarThumb() : null;
        String str3 = "";
        String str4 = (avatarThumb == null || (urls = avatarThumb.getUrls()) == null || urls.size() <= 0) ? "" : (String) ZeusTransformUtils.preCheckCast(urls.get(0), String.class, "com.byted.broadcast.lite");
        String nickName = room != null ? room.getOwner().getNickName() : "";
        com.bytedance.android.livesdk.log.filter.i a2 = h.a().a(Room.class);
        if (ZeusTransformUtils.instanceOf(a2, t.class)) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite");
            if (tVar.a().containsKey(DefaultLivePlayerActivity.LOG_PB)) {
                str3 = (String) ZeusTransformUtils.preCheckCast(tVar.a().get(DefaultLivePlayerActivity.LOG_PB), String.class, "com.byted.broadcast.lite");
            }
        }
        try {
            str4 = URLEncoder.encode(str4, "utf-8");
            nickName = URLEncoder.encode(nickName, "utf-8");
            str3 = URLEncoder.encode(str3, "utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        urlBuilder.addParam("anchor_avatar", str4);
        urlBuilder.addParam("nickname", nickName);
        urlBuilder.addParam(DefaultLivePlayerActivity.LOG_PB, str3);
        urlBuilder.addParam("game_fullscreen", !z ? 1 : 0);
        urlBuilder.addParam("allow_gift", allowGift(room) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        float c = bs.c(context2, bs.a(context2)) / 375.0f;
        d a3 = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(urlBuilder.build()).c((int) (280.0f * c)).d((int) (c * 294.0f)).f(false).d(true).b(true).f(2).h(0).e(0).g(17).a();
        if (ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) a3);
        }
    }

    private void addBaseParams(UrlBuilder urlBuilder, Room room, String str, String str2, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (urlBuilder == null) {
            return;
        }
        com.bytedance.android.livesdk.log.filter.i a2 = h.a().a(s.class);
        String str3 = a2.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "";
        String str4 = a2.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "";
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    urlBuilder.addParam((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), URLEncoder.encode((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
                }
            }
        }
        com.bytedance.android.livesdk.log.filter.i a3 = h.a().a(j.class);
        if (a3.a().containsKey("IESLiveEffectAdTrackExtraServiceKey")) {
            String str5 = (String) ZeusTransformUtils.preCheckCast(a3.a().get("IESLiveEffectAdTrackExtraServiceKey"), String.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(str5)) {
                urlBuilder.addParam("IESLiveEffectAdTrackExtraServiceKey", str5);
            }
        }
        if (a3.a().containsKey("is_other_channel")) {
            String str6 = (String) ZeusTransformUtils.preCheckCast(a3.a().get("is_other_channel"), String.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(str6)) {
                urlBuilder.addParam("is_other_channel", str6);
            }
        }
        urlBuilder.addParam("request_page", str2);
        urlBuilder.addParam("enter_from_merge", str3);
        urlBuilder.addParam("anchor_id", room != null ? room.getOwnerUserId() : "");
        String str7 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, room != null ? String.valueOf(room.getId()) : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        urlBuilder.addParam("request_id", room != null ? room.getRequestId() : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        urlBuilder.addParam("enter_method", str4);
        urlBuilder.addParam("action_type", str);
        if (allowGift(room)) {
            str7 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        }
        urlBuilder.addParam("allow_gift", str7);
    }

    public static String getFansClubRequestPage() {
        return sFansClubRequestPage;
    }

    private String getVideoId() {
        com.bytedance.android.livesdk.log.filter.i a2 = h.a().a(s.class);
        return (a2 == null || a2.a().get("video_id") == null) ? "" : (String) ZeusTransformUtils.preCheckCast(a2.a().get("video_id"), String.class, "com.byted.broadcast.lite");
    }

    private boolean allowGift() {
        return allowGift(((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom());
    }

    private boolean allowGift(Room room) {
        return room == null || room.allowGift();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        String a;
        String b;
        boolean c;

        private a() {
        }
    }
}
