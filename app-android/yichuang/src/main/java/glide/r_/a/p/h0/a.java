package glide.r_.a.p.h0;

import android.content.Context;
import android.text.TextUtils;
import com.luxin.yichuang.bean.CourseBean;
import com.luxin.yichuang.bean.CourseStudyBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.luxin.yichuang.pop.PlayVideoPop;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import java.util.ArrayList;

/* compiled from: CourseUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {

    /* compiled from: CourseUtils.java */
    /* renamed from: glide.r_.a.p.h0.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0199a extends BaseObserver<BaseObjectResponse<CourseStudyBean>> {
        public final /* synthetic */ Context d;

        public C0199a(Context context) {
            this.d = context;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("获取教程失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<CourseStudyBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            if (TextUtils.isEmpty(baseObjectResponse.getData().getCourseUrl())) {
                glide.w_.a.m.b.f("获取教程失败");
                return;
            }
            PlayVideoPop playVideoPop = new PlayVideoPop(this.d);
            playVideoPop.H0(baseObjectResponse.getData());
            playVideoPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: CourseUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b extends BaseObserver<BaseObjectResponse<CourseBean>> {
        public final /* synthetic */ BaseActivity d;

        public b(BaseActivity baseActivity) {
            this.d = baseActivity;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("获取教程失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<CourseBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            if (TextUtils.isEmpty(baseObjectResponse.getData().getCourseUrl())) {
                glide.w_.a.m.b.f("获取教程失败");
                return;
            }
            PlayVideoPop playVideoPop = new PlayVideoPop(this.d);
            CourseStudyBean courseStudyBean = new CourseStudyBean();
            courseStudyBean.setTitle("飞行轨迹教程");
            courseStudyBean.setCourseUrl(baseObjectResponse.getData().getCourseUrl());
            courseStudyBean.setList(new ArrayList());
            playVideoPop.H0(courseStudyBean);
            playVideoPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: CourseUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class c extends BaseObserver<BaseObjectResponse<CourseBean>> {
        public final /* synthetic */ BaseActivity d;

        public c(BaseActivity baseActivity) {
            this.d = baseActivity;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("获取教程失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<CourseBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            if (TextUtils.isEmpty(baseObjectResponse.getData().getCourseUrl())) {
                glide.w_.a.m.b.f("获取教程失败");
                return;
            }
            PlayVideoPop playVideoPop = new PlayVideoPop(this.d);
            CourseStudyBean courseStudyBean = new CourseStudyBean();
            courseStudyBean.setTitle("编排场景组视频教学");
            courseStudyBean.setCourseUrl(baseObjectResponse.getData().getCourseUrl());
            courseStudyBean.setList(new ArrayList());
            playVideoPop.H0(courseStudyBean);
            playVideoPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: CourseUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class d extends BaseObserver<BaseObjectResponse<CourseStudyBean>> {
        public final /* synthetic */ e d;

        public d(e eVar) {
            this.d = eVar;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<CourseStudyBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            this.d.a(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: CourseUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a(CourseStudyBean courseStudyBean);
    }

    public static void a(int i, e eVar) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setId(i);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).M1(linkPromotionRequest), new d(eVar));
    }

    public static void b(Context context, String str) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setKey(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).x(linkPromotionRequest), new C0199a(context));
    }

    public static void c(BaseActivity baseActivity, String str) {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setKey(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).x0(commonRequest).f(baseActivity.k()), new b(baseActivity));
    }

    public static void d(BaseActivity baseActivity) {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setKey("yanbo_topic");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).x0(commonRequest).f(baseActivity.k()), new c(baseActivity));
    }
}
