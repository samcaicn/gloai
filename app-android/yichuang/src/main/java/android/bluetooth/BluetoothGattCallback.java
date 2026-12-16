package android.bluetooth;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class BluetoothGattCallback {
    public void onPhyUpdate(BluetoothGatt gatt, int txPhy, int rxPhy, int status) {
    }

    public void onPhyRead(BluetoothGatt gatt, int txPhy, int rxPhy, int status) {
    }

    public void onConnectionStateChange(BluetoothGatt gatt, int status, int newState) {
    }

    public void onServicesDiscovered(BluetoothGatt gatt, int status) {
    }

    @Deprecated
    public void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
    }

    public void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, byte[] value, int status) {
        onCharacteristicRead(gatt, characteristic, status);
    }

    public void onCharacteristicWrite(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
    }

    @Deprecated
    public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic) {
    }

    public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, byte[] value) {
        onCharacteristicChanged(gatt, characteristic);
    }

    @Deprecated
    public void onDescriptorRead(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
    }

    public void onDescriptorRead(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status, byte[] value) {
        onDescriptorRead(gatt, descriptor, status);
    }

    public void onDescriptorWrite(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
    }

    public void onReliableWriteCompleted(BluetoothGatt gatt, int status) {
    }

    public void onReadRemoteRssi(BluetoothGatt gatt, int rssi, int status) {
    }

    public void onMtuChanged(BluetoothGatt gatt, int mtu, int status) {
    }

    public void onConnectionUpdated(BluetoothGatt gatt, int interval, int latency, int timeout, int status) {
    }

    public void onServiceChanged(BluetoothGatt gatt) {
    }

    public void onSubrateChange(BluetoothGatt gatt, int subrateFactor, int latency, int contNum, int timeout, int status) {
    }
}
