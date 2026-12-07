package com.yunke.versioncontrol.manager;
 class YunkeThreadManager$NamedThreadFactory implements java.util.concurrent.ThreadFactory {
    private final String namePrefix;
    private final java.util.concurrent.atomic.AtomicInteger threadNumber;

    public YunkeThreadManager$NamedThreadFactory(String p3)
    {
        this.threadNumber = new java.util.concurrent.atomic.AtomicInteger(1);
        this.namePrefix = p3;
        return;
    }

    public Thread newThread(Runnable p4)
    {
        String v1_2 = new StringBuilder();
        v1_2.append(this.namePrefix);
        v1_2.append("-");
        v1_2.append(this.threadNumber.getAndIncrement());
        Thread v0_1 = new Thread(p4, v1_2.toString());
        v0_1.setDaemon(0);
        v0_1.setPriority(5);
        return v0_1;
    }
}
