package com.ss.ugc.effectplatform.repository;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.listener.IUpdateTagListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.task.ReadUpdateTagTask;
import com.ss.ugc.effectplatform.task.TaskManager;
import com.ss.ugc.effectplatform.task.WriteUpdateTagTask;
import com.ss.ugc.effectplatform.util.TaskUtil;
import com.ss.ugc.effectplatform.util.ValueConvertUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: UserEffectRepository.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002J8\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00132\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000eJ&\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJT\u0010\u0016\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\u0006\u0010\u0019\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00132\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0018\u0018\u00010\u000eJ*\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u001cH\u0002J \u0010\u001d\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/ss/ugc/effectplatform/repository/UserEffectRepository;", "", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/EffectConfig;)V", "tagsCachedMap", "Lbytekn/foundation/concurrent/SharedReference;", "Lbytekn/foundation/collections/SharedMutableMap;", "", "checkedTagInHashMap", "", "id", "updateTime", "listener", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "", "fetchFavoriteList", "panel", "extraParams", "", "Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse;", "isTagUpdated", "modFavoriteList", "effectIds", "", "isFavorite", "requestWriteTask", "taskID", "Lcom/ss/ugc/effectplatform/listener/IUpdateTagListener;", "updateTag", "WrapWriteUpdateTagListener", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.i.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class UserEffectRepository {
    private c.a.b.b<c.a.a.b<String, String>> a;
    private final EffectConfig b;

    /* compiled from: UserEffectRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ss/ugc/effectplatform/repository/UserEffectRepository$WrapWriteUpdateTagListener;", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "", "()V", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.i.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static abstract class a implements IEffectPlatformBaseListener<String> {
    }

    public UserEffectRepository(EffectConfig effectConfig) {
        l.d(effectConfig, "effectConfig");
        this.b = effectConfig;
        this.a = new c.a.b.b<>((Object) null);
    }

    public static final /* synthetic */ void a(UserEffectRepository userEffectRepository, String str, String str2, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        userEffectRepository.b(str, str2, (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void a(UserEffectRepository userEffectRepository, String str, String str2, String str3, IUpdateTagListener iUpdateTagListener) {
        userEffectRepository.a(str, str2, str3, (IUpdateTagListener) ZeusTransformUtils.wrapperContextForParams(iUpdateTagListener, IUpdateTagListener.class, "com.byted.broadcast.lite"));
    }

    private final void a(String str, String str2, String str3, IUpdateTagListener iUpdateTagListener) {
        IUpdateTagListener iUpdateTagListener2 = (IUpdateTagListener) ZeusTransformUtils.wrapperContextForParams(iUpdateTagListener, IUpdateTagListener.class, "com.byted.broadcast.lite");
        if (this.a.a() == null && iUpdateTagListener2 != null) {
            iUpdateTagListener2.a();
        }
        c.a.a.b bVar = (c.a.a.b) ZeusTransformUtils.preCheckCast(this.a.a(), c.a.a.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            ((Map) ZeusTransformUtils.preCheckCast(bVar, Map.class, "com.byted.broadcast.lite")).put(str2, str3);
            this.b.getL().a(str, (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(new c(iUpdateTagListener2), IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"));
            WriteUpdateTagTask writeUpdateTagTask = new WriteUpdateTagTask(this.b, str, bVar);
            TaskManager a2 = this.b.getA();
            if (a2 != null) {
                a2.a((c.a.f.c) ZeusTransformUtils.preCheckCast(writeUpdateTagTask, c.a.f.c.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: UserEffectRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/ss/ugc/effectplatform/repository/UserEffectRepository$requestWriteTask$wrapUpdateTagListener$1", "Lcom/ss/ugc/effectplatform/repository/UserEffectRepository$WrapWriteUpdateTagListener;", "onFail", "", "failedResult", "", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "response", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.i.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c extends a {
        final /* synthetic */ IUpdateTagListener a;

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(String str, ExceptionResult exception) {
            l.d(exception, "exception");
        }

        c(IUpdateTagListener iUpdateTagListener) {
            this.a = (IUpdateTagListener) ZeusTransformUtils.wrapperContextForParams(iUpdateTagListener, IUpdateTagListener.class, "com.byted.broadcast.lite");
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(String str) {
            a2((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(String str, ExceptionResult exceptionResult) {
            a2((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(String response) {
            l.d(response, "response");
            IUpdateTagListener iUpdateTagListener = this.a;
            if (iUpdateTagListener != null) {
                iUpdateTagListener.a();
            }
        }
    }

    public final String a(String id, String updateTime, IUpdateTagListener iUpdateTagListener) {
        IUpdateTagListener iUpdateTagListener2 = (IUpdateTagListener) ZeusTransformUtils.wrapperContextForParams(iUpdateTagListener, IUpdateTagListener.class, "com.byted.broadcast.lite");
        l.d(id, "id");
        l.d(updateTime, "updateTime");
        String a2 = TaskUtil.a.a();
        if (this.a.a() == null) {
            this.b.getL().a(a2, (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(new d(this, a2, id, updateTime, iUpdateTagListener2), IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"));
            ReadUpdateTagTask readUpdateTagTask = new ReadUpdateTagTask(this.b, a2);
            TaskManager a3 = this.b.getA();
            if (a3 != null) {
                a3.a((c.a.f.c) ZeusTransformUtils.preCheckCast(readUpdateTagTask, c.a.f.c.class, "com.byted.broadcast.lite"));
            }
        } else {
            a(a2, id, updateTime, iUpdateTagListener2);
        }
        return a2;
    }

    /* compiled from: UserEffectRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u00040\u0001J8\u0010\u0005\u001a\u00020\u00062&\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J,\u0010\n\u001a\u00020\u00062\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\u0016¨\u0006\f"}, d2 = {"com/ss/ugc/effectplatform/repository/UserEffectRepository$updateTag$readUpdateTagListener$1", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "onFail", "", "failedResult", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "response", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.i.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class d implements IEffectPlatformBaseListener<HashMap<String, String>> {
        final /* synthetic */ UserEffectRepository a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f1131d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ IUpdateTagListener f1132e;

        d(UserEffectRepository userEffectRepository, String str, String str2, String str3, IUpdateTagListener iUpdateTagListener) {
            IUpdateTagListener iUpdateTagListener2 = (IUpdateTagListener) ZeusTransformUtils.wrapperContextForParams(iUpdateTagListener, IUpdateTagListener.class, "com.byted.broadcast.lite");
            this.a = userEffectRepository;
            this.b = str;
            this.c = str2;
            this.f1131d = str3;
            this.f1132e = iUpdateTagListener2;
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(HashMap<String, String> hashMap) {
            a2((HashMap<String, String>) ZeusTransformUtils.preCheckCast(hashMap, HashMap.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(HashMap<String, String> hashMap, ExceptionResult exceptionResult) {
            a2((HashMap<String, String>) ZeusTransformUtils.preCheckCast(hashMap, HashMap.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(HashMap<String, String> response) {
            l.d(response, "response");
            if (this.a.a.a() == null) {
                c.a.b.c.a(this.a.a, new c.a.a.b(true));
            }
            c.a.a.b bVar = (c.a.a.b) ZeusTransformUtils.preCheckCast(this.a.a.a(), c.a.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.putAll((Map) ZeusTransformUtils.preCheckCast(response, Map.class, "com.byted.broadcast.lite"));
            }
            UserEffectRepository.a(this.a, this.b, this.c, this.f1131d, this.f1132e);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(HashMap<String, String> hashMap, ExceptionResult exception) {
            l.d(exception, "exception");
            if (this.a.a.a() == null) {
                c.a.b.c.a(this.a.a, new c.a.a.b(true));
            }
        }
    }

    private final void b(String str, String str2, IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener) {
        IEffectPlatformBaseListener iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        if (this.a.a() == null && iEffectPlatformBaseListener2 != null) {
            iEffectPlatformBaseListener2.a(true);
        }
        c.a.a.b bVar = (c.a.a.b) ZeusTransformUtils.preCheckCast(this.a.a(), c.a.a.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            if (!bVar.containsKey(str)) {
                if (iEffectPlatformBaseListener2 != null) {
                    iEffectPlatformBaseListener2.a(true);
                }
            } else if (ValueConvertUtil.a.a(str2, -1L) > ValueConvertUtil.a.a((String) ZeusTransformUtils.preCheckCast(bVar.get(str), String.class, "com.byted.broadcast.lite"), -1L)) {
                if (iEffectPlatformBaseListener2 != null) {
                    iEffectPlatformBaseListener2.a(true);
                }
            } else if (iEffectPlatformBaseListener2 != null) {
                iEffectPlatformBaseListener2.a(false);
            }
        }
    }

    public final String a(String id, String updateTime, IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener) {
        IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        l.d(id, "id");
        l.d(updateTime, "updateTime");
        String a2 = TaskUtil.a.a();
        if (this.a.a() == null) {
            this.b.getL().a(a2, (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(new b(this, id, updateTime, iEffectPlatformBaseListener2), IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"));
            ReadUpdateTagTask readUpdateTagTask = new ReadUpdateTagTask(this.b, a2);
            TaskManager a3 = this.b.getA();
            if (a3 != null) {
                a3.a((c.a.f.c) ZeusTransformUtils.preCheckCast(readUpdateTagTask, c.a.f.c.class, "com.byted.broadcast.lite"));
            }
        } else {
            b(id, updateTime, iEffectPlatformBaseListener2);
        }
        return a2;
    }

    /* compiled from: UserEffectRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u00040\u0001J8\u0010\u0005\u001a\u00020\u00062&\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J,\u0010\n\u001a\u00020\u00062\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\u0016¨\u0006\f"}, d2 = {"com/ss/ugc/effectplatform/repository/UserEffectRepository$isTagUpdated$readUpdateTagListener$1", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "onFail", "", "failedResult", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "response", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.i.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements IEffectPlatformBaseListener<HashMap<String, String>> {
        final /* synthetic */ UserEffectRepository a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ IEffectPlatformBaseListener f1130d;

        b(UserEffectRepository userEffectRepository, String str, String str2, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
            IEffectPlatformBaseListener iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
            this.a = userEffectRepository;
            this.b = str;
            this.c = str2;
            this.f1130d = iEffectPlatformBaseListener2;
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(HashMap<String, String> hashMap) {
            a2((HashMap<String, String>) ZeusTransformUtils.preCheckCast(hashMap, HashMap.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(HashMap<String, String> hashMap, ExceptionResult exceptionResult) {
            a2((HashMap<String, String>) ZeusTransformUtils.preCheckCast(hashMap, HashMap.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(HashMap<String, String> response) {
            l.d(response, "response");
            if (this.a.a.a() == null) {
                c.a.b.c.a(this.a.a, new c.a.a.b(true));
            }
            c.a.a.b bVar = (c.a.a.b) ZeusTransformUtils.preCheckCast(this.a.a.a(), c.a.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.putAll((Map) ZeusTransformUtils.preCheckCast(response, Map.class, "com.byted.broadcast.lite"));
            }
            UserEffectRepository.a(this.a, this.b, this.c, this.f1130d);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(HashMap<String, String> hashMap, ExceptionResult exception) {
            l.d(exception, "exception");
            if (this.a.a.a() == null) {
                c.a.b.c.a(this.a.a, new c.a.a.b(true));
            }
            IEffectPlatformBaseListener iEffectPlatformBaseListener = this.f1130d;
            if (iEffectPlatformBaseListener != null) {
                iEffectPlatformBaseListener.a(true);
            }
        }
    }
}
