package com.ss.ugc.live.barrage.barrage;

import android.view.View;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.controller.ScrollBarrageController;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: MultilineBarrage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/ss/ugc/live/barrage/barrage/MultilineBarrage;", "Lcom/ss/ugc/live/barrage/barrage/ViewWrapperBarrage;", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$ISpecificLineBarrage;", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$IBlockMultiLineBarrage;", "view", "Landroid/view/View;", "space", "", "width", "displayLines", "", "config", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "(Landroid/view/View;II[ILcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;)V", "mSpecificLines", "getMSpecificLines", "()[I", "setMSpecificLines", "([I)V", "blockLine", "", "getSpace", "", "getSpecificLine", "isMultiline", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.barrage.MultilineBarrage, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class MultilineBarrage extends ViewWrapperBarrage implements ScrollBarrageController.d, ScrollBarrageController.e {
    private int[] a;

    /* renamed from: f, reason: collision with root package name */
    private final int f1240f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1241g;

    @Override // com.ss.ugc.live.barrage.controller.ScrollBarrageController.e
    public boolean a() {
        return true;
    }

    public /* synthetic */ MultilineBarrage(View view, int i, int i2, int[] iArr, AbsBarrage.Config config, int i3, g gVar) {
        this(view, i, i2, iArr, (i3 & 16) != 0 ? new AbsBarrage.Config(0, 0, 0, null, null, 31, null) : config);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultilineBarrage(View view, int i, int i2, int[] displayLines, AbsBarrage.Config config) {
        super(view, config);
        l.d(view, "view");
        l.d(displayLines, "displayLines");
        l.d(config, "config");
        this.f1240f = i;
        this.f1241g = i2;
        this.a = displayLines;
    }

    public final void a(int[] iArr) {
        this.a = iArr;
    }

    @Override // com.ss.ugc.live.barrage.controller.ScrollBarrageController.e
    public int[] p() {
        int[] iArr = this.a;
        return iArr != null ? iArr : new int[0];
    }

    public float q() {
        return this.f1240f;
    }

    @Override // com.ss.ugc.live.barrage.controller.ScrollBarrageController.d
    public boolean c() {
        return this.c.right + ((float) this.f1240f) > ((float) this.f1241g);
    }
}
