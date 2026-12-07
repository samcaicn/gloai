package com.yunke.home.ui.ttsbank.remote;
final class TTSDetailFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.ttsbank.remote.TTSDetailFragment this$0;

    public TTSDetailFragment$subscribe$1(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        int v1 = 1;
        if (!(p5 instanceof com.android.lib.base.data.a)) {
            if (!(p5 instanceof p.b)) {
                if ((p5 instanceof p.d)) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
                    if (!(((p.d) p5) instanceof p.c)) {
                        if ((((p.d) p5) instanceof p.a)) {
                            if (((java.util.List) ((p.a) p5).c()).size() != com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.O(this.this$0)) {
                                v1 = 0;
                            }
                            com.android.lib.base.ui.c.d(this.this$0, ((java.util.List) ((p.a) p5).c()), new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$subscribe$1$2(v1), 0);
                        }
                    } else {
                        com.android.lib.base.ui.c.d(this.this$0, 0, com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$subscribe$1$1.INSTANCE, 0);
                    }
                }
            } else {
                com.android.lib.base.ui.c.a(this.this$0, ((p.b) p5).a());
            }
        } else {
            if (com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.N(this.this$0) == 1) {
                com.android.lib.base.ui.c.e(this.this$0);
            }
        }
        com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.Q(this.this$0);
        return;
    }
}
