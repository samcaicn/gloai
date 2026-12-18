package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.LeadingMarginSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.v;
import com.lynx.tasm.behavior.shadow.text.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextShadowNode extends BaseTextShadowNode implements com.lynx.tasm.behavior.shadow.e {
    protected v g;
    protected CharSequence h;
    private boolean a = false;
    private com.lynx.tasm.behavior.shadow.k i = null;
    private com.lynx.tasm.behavior.shadow.g j = null;

    public TextShadowNode() {
        d();
    }

    private void d() {
        if (b()) {
            return;
        }
        a(this);
    }

    @Override // com.lynx.tasm.behavior.shadow.LayoutNode
    public void f() {
        if (b()) {
            return;
        }
        this.g = null;
        Q_();
    }

    public boolean P_() {
        return n() == 1 && ZeusTransformUtils.instanceOf(b(0), RawTextShadowNode.class) && com.lynx.tasm.behavior.shadow.m.a(v().k);
    }

    public void Q_() {
        if (P_()) {
            RawTextShadowNode rawTextShadowNode = (RawTextShadowNode) ZeusTransformUtils.preCheckCast(b(0), RawTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String a2 = rawTextShadowNode.a();
            if (rawTextShadowNode.c()) {
                this.h = com.lynx.tasm.behavior.utils.f.a(a2);
            } else {
                this.h = com.lynx.tasm.behavior.utils.f.b(a2);
            }
            if (this.h == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append(this.h);
            b(0, this.h.length(), arrayList);
            Iterator<BaseTextShadowNode.b> it = arrayList.iterator();
            while (it.hasNext()) {
                ((BaseTextShadowNode.b) ZeusTransformUtils.preCheckCast(it.next(), BaseTextShadowNode.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(spannableStringBuilder);
            }
            this.h = spannableStringBuilder;
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        ArrayList arrayList2 = new ArrayList();
        a(spannableStringBuilder2, arrayList2);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((BaseTextShadowNode.b) ZeusTransformUtils.preCheckCast(arrayList2.get(size), BaseTextShadowNode.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(spannableStringBuilder2);
        }
        this.h = spannableStringBuilder2;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void b(int i, int i2, List<BaseTextShadowNode.b> list) {
        List<BaseTextShadowNode.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (v().o != null) {
            list2.add(new BaseTextShadowNode.b(i, i2, new LeadingMarginSpan.Standard((int) v().o.a(h().a()), 0)));
        }
        super.b(i, i2, list2);
        if (v().c == null) {
            list2.add(new BaseTextShadowNode.b(i, i2, new j(-16777216)));
        }
    }

    public long a(LayoutNode layoutNode, float f, com.lynx.tasm.behavior.shadow.i iVar, float f2, com.lynx.tasm.behavior.shadow.i iVar2) {
        TraceEvent.a("text.TextShadowNode.measure");
        try {
            this.g = null;
            if (iVar != com.lynx.tasm.behavior.shadow.i.UNDEFINED && iVar2 != com.lynx.tasm.behavior.shadow.i.UNDEFINED && f == 0.0f && f2 == 0.0f) {
                return com.lynx.tasm.behavior.shadow.j.a(0, 0);
            }
            CharSequence charSequence = this.h;
            if (charSequence == null) {
                return com.lynx.tasm.behavior.shadow.j.a(0, 0);
            }
            if (this.j != null && this.i != null) {
                a((SpannableStringBuilder) ZeusTransformUtils.preCheckCast(charSequence, SpannableStringBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.i, this.j);
            }
            r b = v().b();
            x xVar = new x(charSequence, b, iVar, iVar2, f, f2, this.b, this.a, w());
            try {
                this.g = w.a().a((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), xVar);
            } catch (v.b unused) {
                com.lynx.tasm.c_.c.a().a((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), b.i(), b.e(), new a(this));
                xVar.a().a((String) null);
                try {
                    this.g = w.a().a((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), xVar);
                } catch (v.b e) {
                    throw new RuntimeException(e);
                }
            }
            return com.lynx.tasm.behavior.shadow.j.a(this.g.b(), this.g.c());
        } finally {
            TraceEvent.b("text.TextShadowNode.measure");
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.e
    public com.lynx.tasm.behavior.shadow.l a(com.lynx.tasm.behavior.shadow.k kVar, com.lynx.tasm.behavior.shadow.g gVar) {
        this.i = kVar;
        this.j = gVar;
        long a2 = a(this, kVar.a, kVar.b, kVar.c, kVar.d);
        return new com.lynx.tasm.behavior.shadow.l(com.lynx.tasm.behavior.shadow.j.a(a2), com.lynx.tasm.behavior.shadow.j.b(a2));
    }

    @Override // com.lynx.tasm.behavior.shadow.e
    public void a(com.lynx.tasm.behavior.shadow.b bVar, com.lynx.tasm.behavior.shadow.a aVar) {
        v vVar = this.g;
        if (vVar == null) {
            return;
        }
        a(vVar.a(), (SpannableStringBuilder) ZeusTransformUtils.preCheckCast(this.h, SpannableStringBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bVar, aVar);
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public Object u() {
        if (this.g == null) {
            return null;
        }
        y y = y();
        this.g = null;
        return y;
    }

    public y y() {
        return new y(this.g.a(), v().q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements z.b {
        private WeakReference<ShadowNode> a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(ShadowNode shadowNode) {
            this.a = new WeakReference<>(shadowNode);
        }

        @Override // com.lynx.tasm.behavior.shadow.text.z.b
        public void a(Typeface typeface, int i) {
            ShadowNode shadowNode = (ShadowNode) ZeusTransformUtils.preCheckCast(this.a.get(), ShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (shadowNode == null || shadowNode.s()) {
                return;
            }
            shadowNode.g();
        }
    }

    @LynxProp(name = "tail-color-convert")
    public void setEnableTailColorConvert(boolean z) {
        this.a = z;
        g();
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    @LynxProp(defaultFloat = 1.0E21f, name = "line-height")
    public void setLineHeight(float f) {
        a(f);
    }
}
