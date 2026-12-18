package glide.r_.a.p;

import com.luxin.yichuang.bean.ActivityNotifyBean;
import com.luxin.yichuang.pop.ActivityPop;
import com.luxin.yichuang.pop.CustomBasePop;
import com.luxin.yichuang.pop.NotifyPop;
import com.luxin.yichuang.template.db.entity.ActivityNotifyEntity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.p.m;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: ActivityNotifyUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    public BaseActivity a;
    public boolean b;
    public LinkedList<ActivityNotifyBean> c = new LinkedList<>();

    /* compiled from: ActivityNotifyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<List<ActivityNotifyBean>>> {

        /* compiled from: ActivityNotifyUtils.java */
        /* renamed from: glide.r_.a.p.f$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0197a implements Comparator<ActivityNotifyBean> {
            public C0197a(a aVar) {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(ActivityNotifyBean activityNotifyBean, ActivityNotifyBean activityNotifyBean2) {
                return activityNotifyBean.getType() - activityNotifyBean2.getType();
            }
        }

        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError：" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<ActivityNotifyBean>> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            for (ActivityNotifyBean activityNotifyBean : baseObjectResponse.getData()) {
                glide.w_.a.m.a.c("=====" + activityNotifyBean.toString());
                glide.this.c.offer(activityNotifyBean);
            }
            Collections.sort(glide.this.c, new C0197a(this));
            glide.this.h();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: ActivityNotifyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {
        public final /* synthetic */ ActivityNotifyBean a;
        public final /* synthetic */ ActivityNotifyEntity b;

        /* compiled from: ActivityNotifyUtils.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                glide.this.h();
            }
        }

        public b(ActivityNotifyBean activityNotifyBean, ActivityNotifyEntity activityNotifyEntity) {
            this.a = activityNotifyBean;
            this.b = activityNotifyEntity;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            glide.this.e(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            glide.this.i(this.a, this.b);
            glide.this.a.m().postDelayed(new a(), 300L);
        }
    }

    /* compiled from: ActivityNotifyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends glide.w_.a.g.e {
        public c() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            LoginActivity.i0(glide.this.a, 3);
        }
    }

    /* compiled from: ActivityNotifyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends glide.w_.a.g.e {
        public final /* synthetic */ ActivityNotifyBean a;

        /* compiled from: ActivityNotifyUtils.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements m.b {

            /* compiled from: ActivityNotifyUtils.java */
            /* renamed from: glide.r_.a.p.f$d$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0198a implements Runnable {
                public RunnableC0198a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    glide.this.h();
                }
            }

            public a() {
            }

            @Override // glide.r_.a.p.m.b
            public void a(boolean z) {
                if (z) {
                    glide.w_.a.m.b.f("二维码保存成功！");
                } else {
                    glide.w_.a.m.b.f("二维码保存失败！");
                }
                glide.this.a.m().postDelayed(new RunnableC0198a(), 300L);
            }
        }

        public d(ActivityNotifyBean activityNotifyBean) {
            this.a = activityNotifyBean;
        }

        @Override // glide.w_.a.g.d
        public void c() {
            m.c(glide.this.a, this.a.getPic_url(), m.a() + this.a.getTitle() + ".jpg", new a());
        }
    }

    public f(BaseActivity baseActivity) {
        this.a = baseActivity;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005f, code lost:
    
        if (r0.equals("vip") == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(com.luxin.yichuang.bean.ActivityNotifyBean r7) {
        /*
            r6 = this;
            int r0 = r7.getTo_type()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L21
            java.lang.String r0 = r7.getAnniu_to_where()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb6
            com.six.common.base.BaseActivity r0 = r6.a
            java.lang.String r2 = r7.getTitle()
            java.lang.String r7 = r7.getAnniu_to_where()
            com.six.common.act.WebViewActivity.d0(r0, r2, r7, r1)
            goto Lb6
        L21:
            int r0 = r7.getTo_type()
            r3 = 2
            if (r0 != r3) goto L48
            java.lang.String r0 = r7.getAnniu_to_where()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb6
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r7 = r7.getAnniu_to_where()
            android.net.Uri r7 = android.net.Uri.parse(r7)
            java.lang.String r1 = "android.intent.action.VIEW"
            r0.<init>(r1, r7)
            com.six.common.base.BaseActivity r7 = r6.a
            r7.startActivity(r0)
            goto Lb6
        L48:
            java.lang.String r0 = r7.getAnniu_to_where()
            r0.hashCode()
            r4 = -1
            int r5 = r0.hashCode()
            switch(r5) {
                case -1876454882: goto L6d;
                case 50: goto L62;
                case 116765: goto L59;
                default: goto L57;
            }
        L57:
            r3 = -1
            goto L77
        L59:
            java.lang.String r5 = "vip"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L77
            goto L57
        L62:
            java.lang.String r3 = "2"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L6b
            goto L57
        L6b:
            r3 = 1
            goto L77
        L6d:
            java.lang.String r3 = "保存二维码"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L76
            goto L57
        L76:
            r3 = 0
        L77:
            switch(r3) {
                case 0: goto L9f;
                case 1: goto L7b;
                case 2: goto L7b;
                default: goto L7a;
            }
        L7a:
            goto Lb6
        L7b:
            r6.b = r1
            boolean r7 = glide.w_.a.b.b.n()
            if (r7 != 0) goto L99
            glide.w_.a.g.c r7 = new glide.w_.a.g.c
            com.six.common.base.BaseActivity r0 = r6.a
            r7.<init>(r0)
            glide.r_.a.p.f$c r0 = new glide.r_.a.p.f$c
            r0.<init>()
            java.lang.String r1 = "android.permission.READ_PHONE_STATE"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r7.b(r0, r1)
            return
        L99:
            com.six.common.base.BaseActivity r7 = r6.a
            com.luxin.yichuang.ui.act.VipActivity.W0(r7)
            goto Lb6
        L9f:
            r6.b = r2
            glide.w_.a.g.c r0 = new glide.w_.a.g.c
            com.six.common.base.BaseActivity r1 = r6.a
            r0.<init>(r1)
            glide.r_.a.p.f$d r1 = new glide.r_.a.p.f$d
            r1.<init>(r7)
            java.lang.String r7 = "android.permission.WRITE_EXTERNAL_STORAGE"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            r0.b(r1, r7)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.p.f.e(com.luxin.yichuang.bean.ActivityNotifyBean):void");
    }

    public void f() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).N2(), new a());
    }

    public boolean g() {
        return this.b;
    }

    public void h() {
        ActivityNotifyBean poll = this.c.poll();
        if (poll == null) {
            return;
        }
        glide.w_.a.m.a.c(poll.toString());
        ActivityNotifyEntity c2 = glide.r_.a.n.g.a.a().c(poll.getId());
        if (c2 != null) {
            glide.w_.a.m.a.c("handleActivityNotify:" + c2.toString());
            if (c2.getPush_count_type() == 2 && (System.currentTimeMillis() - c2.getShow_Moment().longValue()) / 86400000 > 0) {
                glide.w_.a.m.a.c("重置显示次数");
                c2.setShow_count(0);
            }
            if (System.currentTimeMillis() - c2.getShow_Moment().longValue() < poll.getInterval() * 60 * 60 * 1000) {
                glide.w_.a.m.a.c(poll.getId() + "号弹窗没到时间");
                h();
                return;
            }
            if (poll.getPush_count() == c2.getShow_count()) {
                h();
                return;
            }
        }
        j(poll, c2);
    }

    public final void i(ActivityNotifyBean activityNotifyBean, ActivityNotifyEntity activityNotifyEntity) {
        ActivityNotifyEntity activityNotifyEntity2 = new ActivityNotifyEntity();
        activityNotifyEntity2.setShow_Moment(Long.valueOf(System.currentTimeMillis()));
        activityNotifyEntity2.setId(Long.valueOf(activityNotifyBean.getId()));
        activityNotifyEntity2.setPush_count(activityNotifyBean.getPush_count());
        activityNotifyEntity2.setPush_count_type(activityNotifyBean.getPush_count_type());
        if (activityNotifyEntity == null) {
            activityNotifyEntity2.setShow_count(1);
            glide.r_.a.n.g.a.a().b(activityNotifyEntity2);
            return;
        }
        glide.w_.a.m.a.c("getShow_count:" + activityNotifyEntity.getShow_count());
        activityNotifyEntity2.setShow_count(activityNotifyEntity.getShow_count() + 1);
        glide.r_.a.n.g.a.a().d(activityNotifyEntity2);
    }

    public final void j(ActivityNotifyBean activityNotifyBean, ActivityNotifyEntity activityNotifyEntity) {
        CustomBasePop activityPop;
        if (activityNotifyBean.getType() != 2) {
            activityPop = new ActivityPop(this.a);
        } else if (activityNotifyBean.getCount_down() == 0) {
            return;
        } else {
            activityPop = new NotifyPop(this.a);
        }
        activityPop.f0(activityNotifyBean);
        activityPop.g0(new b(activityNotifyBean, activityNotifyEntity));
        activityPop.a0();
    }
}
