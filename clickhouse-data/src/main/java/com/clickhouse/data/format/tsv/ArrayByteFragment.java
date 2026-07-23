package com.clickhouse.data.format.tsv;

@Deprecated
public final class ArrayByteFragment extends ByteFragment {

    private ArrayByteFragment(byte[] buf, int start, int len) {
        super(buf, start, len);
    }

    public static ArrayByteFragment wrap(ByteFragment fragment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
