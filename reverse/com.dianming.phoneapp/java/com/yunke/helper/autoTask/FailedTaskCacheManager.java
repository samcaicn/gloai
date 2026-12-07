package com.yunke.helper.autoTask;
public final class FailedTaskCacheManager {
    public static final com.yunke.helper.autoTask.FailedTaskCacheManager a = None;
    private static final String b = "FailedTaskCacheManager";
    private static final String c = "sp_key_failed_tasks_cache_v2";
    private static final java.util.concurrent.ConcurrentHashMap d = None;
    private static final java.util.concurrent.atomic.AtomicBoolean e = None;
    private static final java.util.concurrent.locks.ReentrantReadWriteLock f = None;
    private static final com.google.gson.Gson g = None;
    private static final kotlinx.coroutines.CoroutineScope h = None;
    private static kotlinx.coroutines.Job i = None;
    private static final long j = 1000;
    public static final int k;

    static FailedTaskCacheManager()
    {
        com.yunke.helper.autoTask.FailedTaskCacheManager.a = new com.yunke.helper.autoTask.FailedTaskCacheManager();
        com.yunke.helper.autoTask.FailedTaskCacheManager.d = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.autoTask.FailedTaskCacheManager.e = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.autoTask.FailedTaskCacheManager.f = new java.util.concurrent.locks.ReentrantReadWriteLock();
        com.yunke.helper.autoTask.FailedTaskCacheManager.g = new com.google.gson.Gson();
        com.yunke.helper.autoTask.FailedTaskCacheManager.h = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO().plus(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0)).plus(new com.yunke.helper.autoTask.FailedTaskCacheManager$special$$inlined$CoroutineExceptionHandler$1(kotlinx.coroutines.CoroutineExceptionHandler.Key)));
        com.yunke.helper.autoTask.FailedTaskCacheManager.k = 8;
        return;
    }

    private FailedTaskCacheManager()
    {
        return;
    }

    public static final synthetic java.util.concurrent.locks.ReentrantReadWriteLock a()
    {
        return com.yunke.helper.autoTask.FailedTaskCacheManager.f;
    }

    public static final synthetic com.google.gson.Gson b()
    {
        return com.yunke.helper.autoTask.FailedTaskCacheManager.g;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap c()
    {
        return com.yunke.helper.autoTask.FailedTaskCacheManager.d;
    }

    public static final synthetic Object d(com.yunke.helper.autoTask.FailedTaskCacheManager p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s(p1);
    }

    public static final Object e(java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.autoTask.FailedTaskCacheManager.a.l();
        String v0_2 = com.yunke.common.i.d().getUserId();
        kotlinx.coroutines.CoroutineDispatcher v2_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.autoTask.FailedTaskCacheManager$a(p5, com.yunke.repository.db.AppDB.Companion.get(v2_1).getPendingTasksDao(), v0_2, 0), p6);
    }

    public static final Object f(String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.autoTask.FailedTaskCacheManager.a.l();
        int v0_3 = com.yunke.helper.autoTask.entity.CachedPendingTaskModel.h.c();
        kotlinx.coroutines.CoroutineDispatcher v1_2 = com.yunke.helper.autoTask.FailedTaskCacheManager.f.readLock();
        v1_2.lock();
        com.yunke.helper.autoTask.FailedTaskCacheManager$b v2_0 = com.yunke.helper.autoTask.FailedTaskCacheManager.d.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "memoryCache.values");
        int v3_2 = new java.util.ArrayList();
        com.yunke.helper.autoTask.FailedTaskCacheManager$b v2_1 = v2_0.iterator();
        while (v2_1.hasNext()) {
            Object v4_1 = v2_1.next();
            boolean v5_1 = ((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) v4_1);
            if (kotlin.jvm.internal.Intrinsics.areEqual(v5_1.n(), v0_3)) {
                if (p7 != null) {
                    if (p7.length() != 0) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_1.s(), p7)) {
                        }
                    } else {
                    }
                }
                v3_2.add(v4_1);
            }
        }
        Object v7_1 = kotlin.collections.CollectionsKt.toList(v3_2);
        v1_2.unlock();
        int v0_2 = v7_1.size();
        if (v0_2 != 0) {
            return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.autoTask.FailedTaskCacheManager$b(v0_2, v7_1, 0), p8);
        } else {
            com.yunke.util.j.a("FailedTaskCacheManager", "没有需要回填的今日任务");
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
        }
    }

    public static synthetic Object g(String p0, kotlin.coroutines.Continuation p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p0 = 0;
        }
        return com.yunke.helper.autoTask.FailedTaskCacheManager.f(p0, p1);
    }

    public static final void h()
    {
        String v1_0 = com.yunke.helper.autoTask.FailedTaskCacheManager.i;
        if (v1_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_0, 0, 1, 0);
        }
        kotlinx.coroutines.CoroutineScopeKt.cancel$default(com.yunke.helper.autoTask.FailedTaskCacheManager.h, 0, 1, 0);
        kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.helper.autoTask.FailedTaskCacheManager$c(0), 1, 0);
        com.yunke.util.j.a("FailedTaskCacheManager", "资源清理完成");
        return;
    }

    public static final void i()
    {
        String v3_0;
        String v1_0 = com.yunke.helper.autoTask.FailedTaskCacheManager.f;
        String v2_1 = v1_0.readLock();
        int v4 = 0;
        if (v1_0.getWriteHoldCount() != 0) {
            v3_0 = 0;
        } else {
            v3_0 = v1_0.getReadHoldCount();
        }
        Throwable v5_0 = 0;
        while (v5_0 < v3_0) {
            v2_1.unlock();
            v5_0++;
        }
        String v1_1 = v1_0.writeLock();
        v1_1.lock();
        com.yunke.helper.autoTask.FailedTaskCacheManager.d.clear();
        while (v4 < v3_0) {
            v2_1.lock();
            v4++;
        }
        v1_1.unlock();
        com.yunke.common.utils.b0.s("sp_key_failed_tasks_cache_v2", "");
        com.yunke.util.j.a("FailedTaskCacheManager", "清空所有任务缓存");
        return;
    }

    private final void j()
    {
        kotlinx.coroutines.Job v0_0 = com.yunke.helper.autoTask.FailedTaskCacheManager.i;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        com.yunke.helper.autoTask.FailedTaskCacheManager.i = kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.autoTask.FailedTaskCacheManager.h, 0, 0, new com.yunke.helper.autoTask.FailedTaskCacheManager$d(0), 3, 0);
        return;
    }

    public static final int k()
    {
        int v5_1;
        com.yunke.helper.autoTask.FailedTaskCacheManager.a.l();
        int v0_9 = com.yunke.helper.autoTask.entity.CachedPendingTaskModel.h.c();
        java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v3_3 = com.yunke.helper.autoTask.FailedTaskCacheManager.f;
        String v4_1 = v3_3.readLock();
        if (v3_3.getWriteHoldCount() != 0) {
            v5_1 = 0;
        } else {
            v5_1 = v3_3.getReadHoldCount();
        }
        int v6_1 = 0;
        while (v6_1 < v5_1) {
            v4_1.unlock();
            v6_1++;
        }
        java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v3_2 = v3_3.writeLock();
        v3_2.lock();
        int v6_3 = com.yunke.helper.autoTask.FailedTaskCacheManager.d.entrySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "memoryCache.entries");
        StringBuilder v7_2 = new java.util.ArrayList();
        int v6_4 = v6_3.iterator();
        while (v6_4.hasNext()) {
            String v8_4 = v6_4.next();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) ((java.util.Map$Entry) v8_4).getValue()).n(), v0_9)) {
                v7_2.add(v8_4);
            }
        }
        int v0_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_2, 10));
        int v6_7 = v7_2.iterator();
        while (v6_7.hasNext()) {
            v0_6.add(((String) ((java.util.Map$Entry) v6_7.next()).getKey()));
        }
        int v0_8;
        if (v0_6.isEmpty()) {
            v0_8 = 0;
        } else {
            int v6_9 = v0_6.iterator();
            while (v6_9.hasNext()) {
                com.yunke.helper.autoTask.FailedTaskCacheManager.d.remove(((String) v6_9.next()));
            }
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.autoTask.FailedTaskCacheManager.h, 0, 0, new com.yunke.helper.autoTask.FailedTaskCacheManager$e(0), 3, 0);
            int v6_11 = v0_6.size();
            StringBuilder v7_8 = new StringBuilder();
            v7_8.append("删除非当天任务: 删除了 ");
            v7_8.append(v6_11);
            v7_8.append(" 个任务");
            com.yunke.util.j.a("FailedTaskCacheManager", v7_8.toString());
            v0_8 = v0_6.size();
        }
        int v6_14 = 0;
        while (v6_14 < v5_1) {
            v4_1.lock();
            v6_14++;
        }
        v3_2.unlock();
        return v0_8;
    }

    private final void l()
    {
        if (!com.yunke.helper.autoTask.FailedTaskCacheManager.e.get()) {
            com.yunke.helper.autoTask.FailedTaskCacheManager.m();
        }
        return;
    }

    public static final void m()
    {
        if (com.yunke.helper.autoTask.FailedTaskCacheManager.e.compareAndSet(0, 1)) {
            try {
                com.yunke.helper.autoTask.FailedTaskCacheManager.a.n();
                String v1_1 = com.yunke.helper.autoTask.FailedTaskCacheManager.d.size();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("初始化成功，加载了 ");
                v2_1.append(v1_1);
                v2_1.append(" 个失败任务");
                com.yunke.util.j.a("FailedTaskCacheManager", v2_1.toString());
                return;
            } catch (String v1_4) {
                StringBuilder v2_3 = v1_4.getMessage();
                String v4_2 = new StringBuilder();
                v4_2.append("初始化失败: ");
                v4_2.append(v2_3);
                com.yunke.util.j.c("FailedTaskCacheManager", v4_2.toString());
                String v1_5 = v1_4.getMessage();
                StringBuilder v2_6 = new StringBuilder();
                v2_6.append("FailedTaskCacheManager 初始化失败: ");
                v2_6.append(v1_5);
                com.yunke.util.LogUtils.a.c(v2_6.toString());
                com.yunke.helper.autoTask.FailedTaskCacheManager.e.set(0);
            }
        }
        return;
    }

    private final void n()
    {
        Throwable v0_3 = com.yunke.common.utils.b0.h("sp_key_failed_tasks_cache_v2", "");
        if (android.text.TextUtils.isEmpty(v0_3)) {
            return;
        } else {
            int v3_1;
            Throwable v0_1 = com.yunke.helper.autoTask.FailedTaskCacheManager.g.fromJson(v0_3, new com.yunke.helper.autoTask.FailedTaskCacheManager$loadFromDisk$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "gson.fromJson(json, type)");
            Throwable v0_2 = ((java.util.Map) v0_1);
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v1_3 = com.yunke.helper.autoTask.FailedTaskCacheManager.f;
            String v2_1 = v1_3.readLock();
            int v4 = 0;
            if (v1_3.getWriteHoldCount() != 0) {
                v3_1 = 0;
            } else {
                v3_1 = v1_3.getReadHoldCount();
            }
            java.util.concurrent.ConcurrentHashMap v5_0 = 0;
            while (v5_0 < v3_1) {
                v2_1.unlock();
                v5_0++;
            }
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v1_4 = v1_3.writeLock();
            v1_4.lock();
            java.util.concurrent.ConcurrentHashMap v5_1 = com.yunke.helper.autoTask.FailedTaskCacheManager.d;
            v5_1.clear();
            v5_1.putAll(v0_2);
            while (v4 < v3_1) {
                v2_1.lock();
                v4++;
            }
            v1_4.unlock();
            return;
        }
    }

    public static final Object o(java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.autoTask.FailedTaskCacheManager.a.l();
        String v0_2 = com.yunke.common.i.d().getUserId();
        kotlinx.coroutines.CoroutineDispatcher v2_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.autoTask.FailedTaskCacheManager$f(p5, v0_2, com.yunke.repository.db.AppDB.Companion.get(v2_1).getPendingTasksDao(), 0), p6);
    }

    public static final void p(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        int v4_1;
        com.yunke.helper.autoTask.FailedTaskCacheManager.a.l();
        StringBuilder v1_8 = new StringBuilder();
        v1_8.append(p9);
        v1_8.append("_");
        v1_8.append(p8);
        StringBuilder v1_1 = v1_8.toString();
        java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v2_1 = com.yunke.helper.autoTask.FailedTaskCacheManager.f;
        java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock v3 = v2_1.readLock();
        int v5 = 0;
        if (v2_1.getWriteHoldCount() != 0) {
            v4_1 = 0;
        } else {
            v4_1 = v2_1.getReadHoldCount();
        }
        String v6_0 = 0;
        while (v6_0 < v4_1) {
            v3.unlock();
            v6_0++;
        }
        java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v2_2 = v2_1.writeLock();
        v2_2.lock();
        String v6_1 = com.yunke.helper.autoTask.FailedTaskCacheManager.d;
        if (v6_1.containsKey(v1_1)) {
            v6_1.remove(v1_1);
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("删除成功任务缓存: taskKey=");
            v1_4.append(p8);
            v1_4.append(", userId=");
            v1_4.append(p9);
            com.yunke.util.j.a("FailedTaskCacheManager", v1_4.toString());
        }
        while (v5 < v4_1) {
            v3.lock();
            v5++;
        }
        v2_2.unlock();
        com.yunke.helper.autoTask.FailedTaskCacheManager.a.j();
        return;
    }

    public static final void q(String p17, com.yunke.repository.db.table.PendingTasksModel p18, com.yunke.repository.db.table.AppInstanceModel p19, String p20, String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "failureReason");
        int v10_1;
        com.yunke.helper.autoTask.FailedTaskCacheManager.a.l();
        String v6_2 = p18.getTaskKey();
        String v7_1 = new StringBuilder();
        v7_1.append(p17);
        v7_1.append("_");
        v7_1.append(v6_2);
        String v7_2 = v7_1.toString();
        java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v8_1 = com.yunke.helper.autoTask.FailedTaskCacheManager.f;
        java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock v9 = v8_1.readLock();
        if (v8_1.getWriteHoldCount() != 0) {
            v10_1 = 0;
        } else {
            v10_1 = v8_1.getReadHoldCount();
        }
        com.yunke.util.GsonUtils v12_3 = 0;
        while (v12_3 < v10_1) {
            v9.unlock();
            v12_3++;
        }
        java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock v8_2 = v8_1.writeLock();
        v8_2.lock();
        com.yunke.util.GsonUtils v12_5 = com.yunke.helper.autoTask.FailedTaskCacheManager.d.entrySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_5, "memoryCache.entries");
        StringBuilder v13_9 = new java.util.ArrayList();
        com.yunke.util.GsonUtils v12_6 = v12_5.iterator();
        while (v12_6.hasNext()) {
            String v14_1 = v12_6.next();
            java.util.Map$Entry v15_1 = ((java.util.Map$Entry) v14_1);
            if ((kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) v15_1.getValue()).q(), v6_2)) && (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) v15_1.getValue()).s(), p17))) {
                v13_9.add(v14_1);
            }
        }
        int v11_9 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v13_9, 10));
        com.yunke.util.GsonUtils v12_9 = v13_9.iterator();
        while (v12_9.hasNext()) {
            v11_9.add(((String) ((java.util.Map$Entry) v12_9.next()).getKey()));
        }
        int v11_10 = v11_9.iterator();
        while (v11_10.hasNext()) {
            com.yunke.util.GsonUtils v12_1 = ((String) v11_10.next());
            com.yunke.helper.autoTask.FailedTaskCacheManager.d.remove(v12_1);
            StringBuilder v13_2 = new StringBuilder();
            v13_2.append("替换旧任务: key=");
            v13_2.append(v12_1);
            com.yunke.util.j.a("FailedTaskCacheManager", v13_2.toString());
        }
        StringBuilder v2_5;
        if (p19 == null) {
            v2_5 = 0;
        } else {
            v2_5 = com.yunke.util.GsonUtils.a.d(p19);
        }
        com.yunke.helper.autoTask.FailedTaskCacheManager.d.put(v7_2, com.yunke.helper.autoTask.entity.CachedPendingTaskModel.h.a(p18, p20, p21, v2_5));
        int v11_0 = 0;
        while (v11_0 < v10_1) {
            v9.lock();
            v11_0++;
        }
        v8_2.unlock();
        com.yunke.helper.autoTask.FailedTaskCacheManager.a.j();
        String v1_4 = p18.getTaskType();
        StringBuilder v2_9 = new StringBuilder();
        v2_9.append("保存失败任务: taskKey=");
        v2_9.append(v6_2);
        v2_9.append(", userId=");
        v2_9.append(p17);
        v2_9.append(", taskType=");
        v2_9.append(v1_4);
        v2_9.append(", failureMessage=");
        v2_9.append(p21);
        v2_9.append(", failureReason=");
        v2_9.append(p20);
        v2_9.append(", ");
        com.yunke.util.j.a("FailedTaskCacheManager", v2_9.toString());
        return;
    }

    public static synthetic void r(String p1, com.yunke.repository.db.table.PendingTasksModel p2, com.yunke.repository.db.table.AppInstanceModel p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 4) != 0) {
            p3 = 0;
        }
        if ((p6 & 16) != 0) {
            p5 = 0;
        }
        com.yunke.helper.autoTask.FailedTaskCacheManager.q(p1, p2, p3, p4, p5);
        return;
    }

    private final Object s(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.autoTask.FailedTaskCacheManager$g(0), p4);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public static synthetic Object u(com.yunke.helper.autoTask.FailedTaskCacheManager p1, String p2, java.util.List p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        return p1.t(p2, p3, p4);
    }

    public final Object t(String p4, java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        try {
            if ((p5 != null) && (!p5.isEmpty())) {
                String v2_4 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "mContext");
                String v4_5 = com.yunke.repository.db.AppDB.Companion.get(v2_4).getOpenMoreHostingSettingDao();
                StringBuilder v5_3 = kotlin.collections.CollectionsKt.distinct(p5);
                if (!v5_3.isEmpty()) {
                    String v4_6 = v4_5.updateTaskStartTypeByTaskKeys(v5_3);
                    if (v4_6 != null) {
                        StringBuilder v5_4 = v5_3.size();
                        String v0_4 = new StringBuilder();
                        v0_4.append("批量更新taskStartType成功: 更新了 ");
                        v0_4.append(v4_6);
                        v0_4.append(" 条记录, taskKeys=");
                        v0_4.append(v5_4);
                        com.yunke.util.j.a("FailedTaskCacheManager", v0_4.toString());
                    } else {
                        String v4_9 = v5_3.size();
                        StringBuilder v5_6 = new StringBuilder();
                        v5_6.append("批量更新taskStartType: taskKeys=");
                        v5_6.append(v4_9);
                        v5_6.append("，但未找到匹配记录（可能数据库中不存在这些taskKey）");
                        com.yunke.util.j.a("FailedTaskCacheManager", v5_6.toString());
                    }
                } else {
                    com.yunke.util.j.a("FailedTaskCacheManager", "批量更新taskStartType: 去重后列表为空，跳过更新");
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if ((!android.text.TextUtils.isEmpty(p4)) && (p4 != null)) {
                    String v2_2 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mContext");
                    StringBuilder v5_13 = com.yunke.repository.db.AppDB.Companion.get(v2_2).getOpenMoreHostingSettingDao().updateTaskStartTypeByTaskKey(p4);
                    if (v5_13 != null) {
                        String v0_8 = new StringBuilder();
                        v0_8.append("更新taskStartType成功: 更新记录");
                        v0_8.append(v5_13);
                        v0_8.append(", taskKey=");
                        v0_8.append(p4);
                        com.yunke.util.j.a("FailedTaskCacheManager", v0_8.toString());
                    } else {
                        StringBuilder v5_16 = new StringBuilder();
                        v5_16.append("更新taskStartType: taskKey=");
                        v5_16.append(p4);
                        v5_16.append(" 未找到匹配记录（可能数据库中不存在）");
                        com.yunke.util.j.a("FailedTaskCacheManager", v5_16.toString());
                    }
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
