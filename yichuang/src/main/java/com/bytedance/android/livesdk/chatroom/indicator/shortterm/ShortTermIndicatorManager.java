package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import com.bytedance.android.livesdk.d.mvvm.StatefulViewModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.android.livesdkapi.sti.ShortTermIndicatorEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: ShortTermIndicatorManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u00012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0004H\u0016J\u0010\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0004H\u0016J\u000e\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0011J\u0010\u0010%\u001a\u00020 2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020(2\u0006\u0010!\u001a\u00020\u0004H\u0016J\u0016\u0010)\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u000e0\u000e0\rH\u0016J\u000e\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011J\u0010\u0010,\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0004H\u0016J\u0010\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u000eH\u0016J\b\u0010/\u001a\u00020 H\u0014J\b\u00100\u001a\u00020 H\u0016J\u0010\u00101\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0004H\u0016R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00040\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u000e0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/ShortTermIndicatorManager;", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "Lcom/bytedance/android/livesdk/arch/mvvm/StatefulViewModel;", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "()V", "currentIcons", "Ljava/util/LinkedList;", "kotlin.jvm.PlatformType", "data", "getData", "()Ljava/util/List;", "eventSubject", "Lio/reactivex/subjects/PublishSubject;", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "iconConfig", "", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/ShortTermIndicatorConfig$Element;", "icons", "getIcons", "onIconChanged", "Lio/reactivex/Observable;", "getOnIconChanged", "()Lio/reactivex/Observable;", "shortTouchLazyShowController", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/ShortTouchLazyShowController;", "tag", "", "getTag", "()Ljava/lang/String;", "activate", "", "icon", "add", "addHighPriorityShortTerm", "type", "config", "Lcom/bytedance/android/livesdkapi/depend/model/live/ShortTermIndicatorConfig;", "contains", "", "getNotification", "getPriority", "typeId", "indexOf", "notify", "event", "onCleared", "refresh", "remove", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ShortTermIndicatorManager extends StatefulViewModel<List<? extends ShortTermIcon>, List<? extends ShortTermIcon>> implements IShortTermIndicatorManager {
    private final LinkedList<ShortTermIcon> a;
    private final Map<Integer, ShortTermIndicatorConfig.Element> b;
    private final PublishSubject<ShortTermIndicatorEvent> c;
    private final ShortTouchLazyShowController d;

    public /* synthetic */ Observable getNotification() {
        return (Observable) ZeusTransformUtils.preCheckCast(g(), Observable.class, "com.byted.broadcast.lite");
    }

    public ShortTermIndicatorManager() {
        super(s.a());
        this.a = new LinkedList<>((Collection) ZeusTransformUtils.preCheckCast(b(), Collection.class, "com.byted.broadcast.lite"));
        this.b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        PublishSubject<ShortTermIndicatorEvent> create = PublishSubject.create();
        l.b(create, "PublishSubject.create<ShortTermIndicatorEvent>()");
        this.c = create;
        this.d = new ShortTouchLazyShowController(this);
        j.b().a(e(), "init");
    }

    public String e() {
        return "ShortTermIndicatorManager@" + hashCode();
    }

    @Override // com.bytedance.android.livesdk.d.mvvm.AbsViewModel
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public List<ShortTermIcon> a() {
        return (List) ZeusTransformUtils.preCheckCast(b(), List.class, "com.byted.broadcast.lite");
    }

    public final int a(int i) {
        ShortTermIndicatorConfig.Element element = (ShortTermIndicatorConfig.Element) ZeusTransformUtils.preCheckCast(this.b.get(Integer.valueOf(i)), ShortTermIndicatorConfig.Element.class, "com.byted.broadcast.lite");
        if (element != null) {
            return element.priority;
        }
        return Integer.MAX_VALUE;
    }

    public final void b(int i) {
        this.d.a(i);
    }

    public void onCleared() {
        j.b().a(e(), "onCleared");
        this.a.clear();
        a((ShortTermIndicatorManager) s.a());
        this.d.a();
    }

    public List<ShortTermIcon> getIcons() {
        return (List) ZeusTransformUtils.preCheckCast(c(), List.class, "com.byted.broadcast.lite");
    }

    public Observable<List<ShortTermIcon>> getOnIconChanged() {
        return d();
    }

    public void refresh() {
        a((ShortTermIndicatorManager) s.l((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")));
    }

    public void add(ShortTermIcon icon) {
        int i;
        l.d(icon, "icon");
        if (this.d.a(icon)) {
            int a = a(icon.getTypeId());
            List list = (List) ZeusTransformUtils.preCheckCast(this.a, List.class, "com.byted.broadcast.lite");
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    i = -1;
                    break;
                } else {
                    if (a(((ShortTermIcon) ZeusTransformUtils.preCheckCast(listIterator.previous(), ShortTermIcon.class, "com.byted.broadcast.lite")).getTypeId()) < a) {
                        i = listIterator.nextIndex();
                        break;
                    }
                }
            }
            int i2 = i + 1;
            j.b().a(e(), "add: icon=" + icon + " priority=" + a + " currentSize=" + ((List) ZeusTransformUtils.preCheckCast(b(), List.class, "com.byted.broadcast.lite")).size() + " position=" + i2);
            this.a.add(i2, icon);
            a((ShortTermIndicatorManager) s.l((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")));
        }
    }

    public void activate(ShortTermIcon icon) {
        l.d(icon, "icon");
        int indexOf = this.a.indexOf(icon);
        int i = -1;
        if (indexOf == -1) {
            j.b().d(e(), "activate: icon=" + icon + " does not exist");
            return;
        }
        this.a.remove(indexOf);
        int a = a(icon.getTypeId());
        List list = (List) ZeusTransformUtils.preCheckCast(this.a, List.class, "com.byted.broadcast.lite");
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            if (a(((ShortTermIcon) ZeusTransformUtils.preCheckCast(listIterator.previous(), ShortTermIcon.class, "com.byted.broadcast.lite")).getTypeId()) < a) {
                i = listIterator.nextIndex();
                break;
            }
        }
        int i2 = i + 1;
        j.b().a(e(), "activate: icon=" + icon + " selfPos=" + indexOf + " targetPos=" + i2);
        this.a.add(i2, icon);
        a((ShortTermIndicatorManager) s.l((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")));
    }

    public void remove(ShortTermIcon icon) {
        l.d(icon, "icon");
        boolean remove = this.a.remove(icon);
        j.b().a(e(), "remove: icon=" + icon + " success=" + remove);
        a((ShortTermIndicatorManager) s.l((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")));
    }

    public boolean contains(ShortTermIcon icon) {
        l.d(icon, "icon");
        return this.a.contains(icon);
    }

    public void config(ShortTermIndicatorConfig config) {
        l.d(config, "config");
        Map<Integer, ShortTermIndicatorConfig.Element> map = this.b;
        Map<? extends Integer, ? extends ShortTermIndicatorConfig.Element> map2 = config.elements;
        if (map2 == null) {
            map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
        map.putAll(map2);
    }

    public void notify(ShortTermIndicatorEvent event) {
        l.d(event, "event");
        j.b().a(e(), "notify: event=" + event);
        this.c.onNext(event);
    }

    public PublishSubject<ShortTermIndicatorEvent> g() {
        return this.c;
    }

    public int indexOf(ShortTermIcon icon) {
        l.d(icon, "icon");
        return this.a.indexOf(icon);
    }
}
