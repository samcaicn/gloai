package com.yunke.base.data.storage;
final class StorageManager$_stable$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.base.data.storage.StorageManager this$0;

    public StorageManager$_stable$2(com.yunke.base.data.storage.StorageManager p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final y.d invoke()
    {
        String v0_3;
        y.d v1_5 = com.yunke.base.data.storage.StorageManager.b(this.this$0).a(com.yunke.base.data.storage.StorageManager.a(this.this$0));
        if (!com.yunke.base.YKAppContext.Companion.getContext().isMainProcess()) {
            v0_3 = "live-app-stable-cache-id";
        } else {
            v0_3 = "app-stable-cache-id";
        }
        return v1_5.c(v0_3).a();
    }
}
