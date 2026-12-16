package java.sql;

/* compiled from: DriverManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class DriverInfo {
    final Driver driver;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DriverInfo(Driver driver) {
        this.driver = driver;
    }

    public boolean equals(Object other) {
        return (other instanceof DriverInfo) && this.driver == ((DriverInfo) other).driver;
    }

    public int hashCode() {
        return this.driver.hashCode();
    }

    public String toString() {
        return "driver[className=" + ((Object) this.driver) + "]";
    }
}
