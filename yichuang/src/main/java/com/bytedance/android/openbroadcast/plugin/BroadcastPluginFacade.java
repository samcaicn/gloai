package com.bytedance.android.openbroadcast.plugin;

import com.bytedance.android.live.base.api.IOuterBroadcastServiceWrapper;
import com.bytedance.android.openbroadcast.broadcast.BroadcastAuth;
import com.bytedance.android.openbroadcast.broadcast.BroadcastImpl;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastAuthWrapper;
import com.bytedance.android.openbroadcast.wrapper.InitBroadcastListenerWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastInitConfigWrapper;
import com.bytedance.android.openlive.OpenLiveBackdoor;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: BroadcastPluginFacade.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0001H\u0007J\b\u0010\u0004\u001a\u00020\u0001H\u0007J\b\u0010\u0005\u001a\u00020\u0001H\u0007J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/BroadcastPluginFacade;", "", "()V", "getBroadcastAuth", "getBroadcastImpl", "getOuterBroadcastService", "initBroadcastInPlugin", "", MetadataParser.ParserState.START_CONFIG, "initCallback", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastPluginFacade {
    public static final BroadcastPluginFacade INSTANCE = new BroadcastPluginFacade();

    private BroadcastPluginFacade() {
    }

    @JvmStatic
    public static final void initBroadcastInPlugin(Object config, Object initCallback) {
        l.e(config, MetadataParser.ParserState.START_CONFIG);
        l.e(initCallback, "initCallback");
        BroadcastPluginInitEntrance.INSTANCE.initBroadcastInPlugin((BroadcastInitConfigWrapper) WrapperUtils.INSTANCE.convert2WrapperModel(config, BroadcastInitConfigWrapper.class), (InitBroadcastListenerWrapper) WrapperUtils.INSTANCE.convert2WrapperInterface(initCallback, InitBroadcastListenerWrapper.class));
    }

    @JvmStatic
    public static final Object getBroadcastAuth() {
        return WrapperUtils.INSTANCE.convert2BaseInterface(BroadcastAuth.a, IBroadcastAuthWrapper.class);
    }

    @JvmStatic
    public static final Object getBroadcastImpl() {
        return WrapperUtils.INSTANCE.convert2BaseInterface(BroadcastImpl.a, IBroadcastApiWrapper.class);
    }

    @JvmStatic
    public static final Object getOuterBroadcastService() {
        WrapperUtils wrapperUtils = WrapperUtils.INSTANCE;
        IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
        l.c(outerBroadcastService, "getOuterBroadcastService()");
        return wrapperUtils.convert2BaseInterface(outerBroadcastService, IOuterBroadcastServiceWrapper.class);
    }
}
