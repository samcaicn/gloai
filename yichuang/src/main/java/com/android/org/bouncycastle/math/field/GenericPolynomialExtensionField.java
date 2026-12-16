package com.android.org.bouncycastle.math.field;

import com.android.org.bouncycastle.util.Integers;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class GenericPolynomialExtensionField implements FiniteField {
    public final GF2Polynomial minimalPolynomial;
    public final FiniteField subfield;

    public GenericPolynomialExtensionField(PrimeField primeField, GF2Polynomial gF2Polynomial) {
        this.subfield = primeField;
        this.minimalPolynomial = gF2Polynomial;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericPolynomialExtensionField)) {
            return false;
        }
        GenericPolynomialExtensionField genericPolynomialExtensionField = (GenericPolynomialExtensionField) obj;
        if (this.subfield.equals(genericPolynomialExtensionField.subfield) && this.minimalPolynomial.equals(genericPolynomialExtensionField.minimalPolynomial)) {
            return true;
        }
        return false;
    }

    @Override // com.android.org.bouncycastle.math.field.FiniteField
    public final BigInteger getCharacteristic() {
        return this.subfield.getCharacteristic();
    }

    @Override // com.android.org.bouncycastle.math.field.FiniteField
    public final int getDimension() {
        return this.subfield.getDimension() * this.minimalPolynomial.exponents[r2.length - 1];
    }

    public final int hashCode() {
        return Integers.rotateLeft(this.minimalPolynomial.hashCode(), 16) ^ this.subfield.hashCode();
    }
}
