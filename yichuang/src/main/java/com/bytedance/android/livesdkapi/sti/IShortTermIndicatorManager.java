package com.bytedance.android.livesdkapi.sti;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;

/* compiled from: IShortTermIndicatorManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H&J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H&J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0004H&J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\bH&J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u0004H&J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0014H&J\b\u0010\u0019\u001a\u00020\fH\u0016J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "", "icons", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "getIcons", "()Ljava/util/List;", "onIconChanged", "Lio/reactivex/Observable;", "getOnIconChanged", "()Lio/reactivex/Observable;", "activate", "", "icon", "add", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/depend/model/live/ShortTermIndicatorConfig;", "contains", "", "getNotification", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "indexOf", "", "notify", Api.KEY_V1, "refresh", "remove", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IShortTermIndicatorManager {

    /* compiled from: IShortTermIndicatorManager.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static void refresh(IShortTermIndicatorManager iShortTermIndicatorManager) {
        }
    }

    void activate(ShortTermIcon icon);

    void add(ShortTermIcon icon);

    void config(ShortTermIndicatorConfig config);

    boolean contains(ShortTermIcon icon);

    List<ShortTermIcon> getIcons();

    Observable<ShortTermIndicatorEvent> getNotification();

    Observable<List<ShortTermIcon>> getOnIconChanged();

    int indexOf(ShortTermIcon icon);

    void notify(ShortTermIndicatorEvent event);

    void refresh();

    void remove(ShortTermIcon icon);
}
