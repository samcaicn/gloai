package com.bytedance.android.livesdk.gift.effect.entry.d;

import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.w;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.gift.effect.entry.d.b;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;

/* compiled from: TextParseInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c implements b {
    static /* synthetic */ void a(c cVar, b.a aVar, com.bytedance.android.livesdk.gift.effect.entry.e.a aVar2) {
        cVar.b((b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite"), aVar2);
    }

    @Override // com.bytedance.android.livesdk.gift.effect.entry.d.b
    public boolean a(b.a aVar, com.bytedance.android.livesdk.gift.effect.entry.e.a aVar2) {
        ex.a k;
        b.a aVar3 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        if (aVar2 != null && (k = aVar2.k()) != null && k.d() != null) {
            Text d = k.d();
            if (!Lists.isEmpty(e.b(d))) {
                com.bytedance.android.live.core.b_.a.b("TextParseInterceptor", "intercept message due to downloading img");
                new w().a(e.b(d), new w.a(this, aVar3, aVar2) { // from class: com.bytedance.android.livesdk.gift.effect.entry.d.c.1
                    final /* synthetic */ b.a a;
                    final /* synthetic */ com.bytedance.android.livesdk.gift.effect.entry.e.a b;
                    final /* synthetic */ c c;

                    {
                        b.a aVar4 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar3, b.a.class, "com.byted.broadcast.lite");
                        this.c = this;
                        this.a = aVar4;
                        this.b = aVar2;
                    }

                    public void a() {
                        com.bytedance.android.live.core.b_.a.b("TextParseInterceptor", "download image success");
                        c.a(this.c, this.a, this.b);
                    }

                    public void b() {
                        com.bytedance.android.live.core.b_.a.e("TextParseInterceptor", "download image failed");
                        c.a(this.c, this.a, this.b);
                    }

                    public void c() {
                        com.bytedance.android.live.core.b_.a.e("TextParseInterceptor", "download image timeout");
                        c.a(this.c, this.a, this.b);
                    }
                });
                return true;
            }
        }
        return aVar3.a(aVar2);
    }

    private void b(b.a aVar, com.bytedance.android.livesdk.gift.effect.entry.e.a aVar2) {
        Observable.just(0).compose(j.a()).subscribe(new Consumer<Integer>(this, (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite"), aVar2) { // from class: com.bytedance.android.livesdk.gift.effect.entry.d.c.2
            final /* synthetic */ b.a a;
            final /* synthetic */ com.bytedance.android.livesdk.gift.effect.entry.e.a b;
            final /* synthetic */ c c;

            {
                b.a aVar3 = (b.a) ZeusTransformUtils.wrapperContextForParams(r4, b.a.class, "com.byted.broadcast.lite");
                this.c = this;
                this.a = aVar3;
                this.b = aVar2;
            }

            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
            }

            public void a(Integer num) throws Exception {
                com.bytedance.android.livesdk.gift.effect.entry.c.b a = this.a.a();
                if (a != null) {
                    a.b(this.b);
                }
            }
        });
    }
}
