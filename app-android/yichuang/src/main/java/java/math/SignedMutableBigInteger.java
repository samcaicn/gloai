package java.math;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SignedMutableBigInteger extends MutableBigInteger {
    int sign;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SignedMutableBigInteger() {
        this.sign = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SignedMutableBigInteger(int val) {
        super(val);
        this.sign = 1;
    }

    SignedMutableBigInteger(MutableBigInteger val) {
        super(val);
        this.sign = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void signedAdd(SignedMutableBigInteger addend) {
        if (this.sign == addend.sign) {
            add(addend);
        } else {
            this.sign *= subtract(addend);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void signedAdd(MutableBigInteger addend) {
        if (this.sign == 1) {
            add(addend);
        } else {
            this.sign *= subtract(addend);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void signedSubtract(SignedMutableBigInteger addend) {
        if (this.sign == addend.sign) {
            this.sign *= subtract(addend);
        } else {
            add(addend);
        }
    }

    void signedSubtract(MutableBigInteger addend) {
        if (this.sign == 1) {
            this.sign *= subtract(addend);
        } else {
            add(addend);
        }
        if (this.intLen == 0) {
            this.sign = 1;
        }
    }

    @Override // java.math.MutableBigInteger
    public String toString() {
        return toBigInteger(this.sign).toString();
    }
}
