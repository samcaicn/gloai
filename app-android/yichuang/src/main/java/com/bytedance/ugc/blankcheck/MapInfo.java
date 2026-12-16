package com.bytedance.ugc.blankcheck;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ugc.blankcheck.UGCBlankViewCheck;
import com.bytedance.ugc.glue.UGCTools;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: MapInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J.\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003J(\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u0007j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/ugc/blankcheck/MapInfo;", "", "width", "", "height", "(II)V", "list", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "unitSize", LynxVideoManagerLite.FILL, "", "left", "top", "right", "bottom", "mark", "report", "view", "Landroid/view/View;", "type", "", "extras", "Lorg/json/JSONObject;", "onCheckListener", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnCheckListener;", "show", "FlagView", "SyncRunnable", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ugc.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MapInfo {
    private final int a = UGCTools.getPxByDp(5.0f);
    private final ArrayList<Integer[]> b = new ArrayList<>();
    private final int c;
    private final int d;

    public MapInfo(int i, int i2) {
        this.c = i;
        this.d = i2;
    }

    public final void a(int i, int i2, int i3, int i4, int i5) {
        if (i5 != 0) {
            this.b.add(new Integer[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
        }
    }

    public final void a(View view, String str, JSONObject jSONObject, UGCBlankViewCheck.c cVar) {
        l.d(view, "view");
        l.d(str, "type");
        l.d(cVar, "onCheckListener");
        char c = 1;
        int i = this.d - 1;
        int i2 = this.a;
        int i3 = (i / i2) + 1;
        int i4 = ((this.c - 1) / i2) + 1;
        int i5 = i3 * i4;
        int[] iArr = new int[i5];
        for (Integer[] numArr : (Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            int max = Math.max(0, numArr[0].intValue() / this.a);
            int max2 = Math.max(0, numArr[c].intValue() / this.a);
            int min = Math.min(i4 - 1, numArr[2].intValue() / this.a);
            int min2 = Math.min(i3 - 1, numArr[3].intValue() / this.a);
            if (max2 <= min2) {
                while (true) {
                    if (max <= min) {
                        int i6 = max;
                        while (true) {
                            iArr[(max2 * i4) + i6] = numArr[4].intValue();
                            if (i6 == min) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (max2 != min2) {
                        max2++;
                    }
                }
            }
            c = 1;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            if (iArr[i8] == 1) {
                i7++;
            }
        }
        cVar.a(view, str, i5, i7, i5 - i7, jSONObject);
    }

    public final void a(View view) {
        l.d(view, "view");
        if (!ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            view = null;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (viewGroup != null) {
            UGCTools.mainHandler.post((Runnable) ZeusTransformUtils.preCheckCast(new b(this, viewGroup), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MapInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/ugc/blankcheck/MapInfo$SyncRunnable;", "Ljava/lang/Runnable;", "mapInfo", "Lcom/bytedance/ugc/blankcheck/MapInfo;", "viewGroup", "Landroid/view/ViewGroup;", "(Lcom/bytedance/ugc/blankcheck/MapInfo;Landroid/view/ViewGroup;)V", "run", "", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ugc.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Runnable {
        private final MapInfo a;
        private final ViewGroup b;

        public b(MapInfo mapInfo, ViewGroup viewGroup) {
            l.d(mapInfo, "mapInfo");
            l.d(viewGroup, "viewGroup");
            this.a = mapInfo;
            this.b = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            int childCount = this.b.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = this.b.getChildAt(i);
                if (ZeusTransformUtils.instanceOf(childAt, a.class)) {
                    this.b.removeView(childAt);
                    break;
                }
                i++;
            }
            a aVar = new a(this.a, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.b.addView((View) ZeusTransformUtils.preCheckCast(aVar, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new ViewGroup.LayoutParams(-1, -1));
            aVar.setAlpha(0.1f);
        }
    }

    /* compiled from: MapInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/ugc/blankcheck/MapInfo$FlagView;", "Landroid/view/View;", "mapInfo", "Lcom/bytedance/ugc/blankcheck/MapInfo;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ugc/blankcheck/MapInfo;Landroid/content/Context;)V", "paint", "Landroid/graphics/Paint;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ugc.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends View {
        private final Paint a;
        private final MapInfo b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.bytedance.ugc.blankcheck.MapInfo r3, android.content.Context r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.String r0 = "mapInfo"
                kotlin.jvm.internal.l.d(r3, r0)
                r2.<init>(r4)
                r2.b = r3
                android.graphics.Paint r3 = new android.graphics.Paint
                r3.<init>()
                android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL_AND_STROKE
                r3.setStyle(r4)
                r2.a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ugc.blankcheck.MapInfo.a.<init>(com.bytedance.ugc.a.b, android.content.Context):void");
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            if (UGCBlankViewCheck.a.a() && canvas != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.b.b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (it.hasNext()) {
                    this.a.setColor(((Integer[]) it.next())[4].intValue() != 1 ? -65536 : -16711936);
                    canvas.drawRect(r1[0].intValue(), r1[1].intValue(), r1[2].intValue(), r1[3].intValue(), this.a);
                }
            }
        }
    }
}
