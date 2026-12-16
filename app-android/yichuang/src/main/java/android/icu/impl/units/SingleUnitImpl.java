package android.icu.impl.units;

import android.icu.util.MeasureUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class SingleUnitImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int index = -1;
    private String simpleUnitID = "";
    private int dimensionality = 1;
    private MeasureUnit.MeasurePrefix unitPrefix = MeasureUnit.MeasurePrefix.ONE;

    public SingleUnitImpl copy() {
        SingleUnitImpl result = new SingleUnitImpl();
        result.index = this.index;
        result.dimensionality = this.dimensionality;
        result.simpleUnitID = this.simpleUnitID;
        result.unitPrefix = this.unitPrefix;
        return result;
    }

    public MeasureUnit build() {
        MeasureUnitImpl measureUnit = new MeasureUnitImpl(this);
        return measureUnit.build();
    }

    public String getNeutralIdentifier() {
        StringBuilder result = new StringBuilder();
        int absPower = Math.abs(getDimensionality());
        if (absPower != 1) {
            if (absPower == 2) {
                result.append("square-");
            } else if (absPower == 3) {
                result.append("cubic-");
            } else if (absPower <= 15) {
                result.append("pow");
                result.append(absPower);
                result.append('-');
            } else {
                throw new IllegalArgumentException("Unit Identifier Syntax Error");
            }
        }
        result.append(getPrefix().getIdentifier());
        result.append(getSimpleUnitID());
        return result.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int compareTo(SingleUnitImpl other) {
        int thisCategoryIndex;
        int otherCategoryIndex;
        if (this.dimensionality < 0 && other.dimensionality > 0) {
            return 1;
        }
        if ((this.dimensionality > 0 && other.dimensionality < 0) || (thisCategoryIndex = UnitsData.getCategoryIndexOfSimpleUnit(this.index)) < (otherCategoryIndex = UnitsData.getCategoryIndexOfSimpleUnit(other.index))) {
            return -1;
        }
        if (thisCategoryIndex > otherCategoryIndex) {
            return 1;
        }
        if (this.index < other.index) {
            return -1;
        }
        if (this.index > other.index) {
            return 1;
        }
        int unitBase = this.unitPrefix.getBase();
        int otherUnitBase = other.unitPrefix.getBase();
        int unitPowerComp = unitBase == 1024 ? this.unitPrefix.getPower() * 3 : this.unitPrefix.getPower();
        int otherUnitPowerComp = otherUnitBase == 1024 ? other.unitPrefix.getPower() * 3 : other.unitPrefix.getPower();
        if (unitPowerComp < otherUnitPowerComp) {
            return 1;
        }
        if (unitPowerComp > otherUnitPowerComp) {
            return -1;
        }
        if (unitBase < otherUnitBase) {
            return 1;
        }
        return unitBase > otherUnitBase ? -1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isCompatibleWith(SingleUnitImpl other) {
        return compareTo(other) == 0;
    }

    public String getSimpleUnitID() {
        return this.simpleUnitID;
    }

    public void setSimpleUnit(int simpleUnitIndex, String[] simpleUnits) {
        this.index = simpleUnitIndex;
        this.simpleUnitID = simpleUnits[simpleUnitIndex];
    }

    public int getDimensionality() {
        return this.dimensionality;
    }

    public void setDimensionality(int dimensionality) {
        this.dimensionality = dimensionality;
    }

    public MeasureUnit.MeasurePrefix getPrefix() {
        return this.unitPrefix;
    }

    public void setPrefix(MeasureUnit.MeasurePrefix unitPrefix) {
        this.unitPrefix = unitPrefix;
    }

    public int getIndex() {
        return this.index;
    }
}
