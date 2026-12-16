package com.bytedance.android.livesdkapi.sti.framework;

import android.view.View;
import com.bytedance.android.livesdkapi.sti.framework.IShortTouchLifeCycle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: IIconModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0002&'J)\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0012\u001a\u00028\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0002\u0010\u0015J!\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00028\u00002\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0010H\u0016J\b\u0010\u001d\u001a\u00020\u0010H&J\u0016\u0010\u001e\u001a\u00020\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H&J\b\u0010!\u001a\u00020\u0010H\u0016J\u0018\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%H\u0016R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;", "STATE", "", "Lcom/bytedance/android/livesdkapi/sti/framework/IShortTouchLifeCycle;", "iconHeight", "", "getIconHeight", "()I", "iconWidth", "getIconWidth", "initialState", "getInitialState", "()Ljava/lang/Object;", "typeId", "getTypeId", "applyState", "", "prevState", "curState", "icon", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;)V", "getEntryViewForState", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "state", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "getViewForState", "(Ljava/lang/Object;)Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "onAppear", "onClick", "onCreate", "service", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconService;", "onDestroy", "onEntryEvent", "entryView", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryEvent;", "EntryEvent", "EntryView", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IIconModel<STATE> extends IShortTouchLifeCycle {

    /* compiled from: IIconModel.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static <STATE> void onAppear(IIconModel<STATE> iIconModel) {
        }

        public static <STATE> void onDestroy(IIconModel<STATE> iIconModel) {
        }

        public static <STATE> void onEntryEvent(IIconModel<STATE> iIconModel, EntryView entryView, EntryEvent entryEvent) {
            l.d(entryView, "entryView");
            l.d(entryEvent, Api.KEY_V1);
        }

        public static <STATE> void onPause(IIconModel<STATE> iIconModel) {
            IShortTouchLifeCycle.DefaultImpls.onPause((IShortTouchLifeCycle) ZeusTransformUtils.preCheckCast((IIconModel) ZeusTransformUtils.wrapperContextForParams(iIconModel, IIconModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), IShortTouchLifeCycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public static <STATE> void onResume(IIconModel<STATE> iIconModel) {
            IShortTouchLifeCycle.DefaultImpls.onResume((IShortTouchLifeCycle) ZeusTransformUtils.preCheckCast((IIconModel) ZeusTransformUtils.wrapperContextForParams(iIconModel, IIconModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), IShortTouchLifeCycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: IIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryEvent;", "", "(Ljava/lang/String;I)V", "Start", "End", "Skip", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EntryEvent {
        Start,
        End,
        Skip;

        public static EntryEvent valueOf(String str) {
            return (EntryEvent) ZeusTransformUtils.preCheckCast(Enum.valueOf(EntryEvent.class, str), EntryEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    void applyState(STATE prevState, STATE curState, IconTemplate icon);

    EntryView getEntryViewForState(STATE state, STATE prevState);

    int getIconHeight();

    int getIconWidth();

    STATE getInitialState();

    int getTypeId();

    IconTemplate getViewForState(STATE state);

    void onAppear();

    void onClick();

    void onCreate(IIconService<STATE> service);

    void onDestroy();

    void onEntryEvent(EntryView entryView, EntryEvent event);

    /* compiled from: IIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "", "view", "Landroid/view/View;", "displayDuration", "", "clipToBounds", "", "(Landroid/view/View;JZ)V", "getClipToBounds", "()Z", "getDisplayDuration", "()J", "getView", "()Landroid/view/View;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class EntryView {
        private final boolean clipToBounds;
        private final long displayDuration;
        private final View view;

        public static /* synthetic */ EntryView copy$default(EntryView entryView, View view, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                view = entryView.view;
            }
            if ((i & 2) != 0) {
                j = entryView.displayDuration;
            }
            if ((i & 4) != 0) {
                z = entryView.clipToBounds;
            }
            return entryView.copy(view, j, z);
        }

        /* renamed from: component1, reason: from getter */
        public final View getView() {
            return this.view;
        }

        /* renamed from: component2, reason: from getter */
        public final long getDisplayDuration() {
            return this.displayDuration;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getClipToBounds() {
            return this.clipToBounds;
        }

        public final EntryView copy(View view, long displayDuration, boolean clipToBounds) {
            l.d(view, "view");
            return new EntryView(view, displayDuration, clipToBounds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, EntryView.class)) {
                return false;
            }
            EntryView entryView = (EntryView) ZeusTransformUtils.preCheckCast(other, EntryView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return l.a(this.view, entryView.view) && this.displayDuration == entryView.displayDuration && this.clipToBounds == entryView.clipToBounds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            View view = this.view;
            int hashCode = view != null ? view.hashCode() : 0;
            long j = this.displayDuration;
            int i = ((hashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            boolean z = this.clipToBounds;
            int i2 = z;
            if (z != 0) {
                i2 = 1;
            }
            return i + i2;
        }

        public String toString() {
            return "EntryView(view=" + this.view + ", displayDuration=" + this.displayDuration + ", clipToBounds=" + this.clipToBounds + ")";
        }

        public EntryView(View view, long j, boolean z) {
            l.d(view, "view");
            this.view = view;
            this.displayDuration = j;
            this.clipToBounds = z;
        }

        public final View getView() {
            return this.view;
        }

        public final long getDisplayDuration() {
            return this.displayDuration;
        }

        public /* synthetic */ EntryView(View view, long j, boolean z, int i, g gVar) {
            this(view, (i & 2) != 0 ? 1000L : j, (i & 4) != 0 ? true : z);
        }

        public final boolean getClipToBounds() {
            return this.clipToBounds;
        }
    }
}
