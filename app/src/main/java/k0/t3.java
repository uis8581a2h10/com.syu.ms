package k0;

/* JADX INFO: loaded from: classes2.dex */
public class t3 extends nt {
    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        if (bArr[i2 + 1] != 115) {
            return;
        }
        byte b2 = bArr[i2 + 2];
        st.z0(10, (b2 >> 6) & 1);
        st.z0(12, (b2 >> 4) & 1);
        st.z0(13, (b2 >> 3) & 1);
        st.z0(14, (b2 >> 1) & 1);
        byte b3 = bArr[i2 + 3];
        st.z0(16, (b3 >> 7) & 1);
        st.z0(11, (b3 >> 6) & 1);
        st.z0(27, bArr[i2 + 4]);
        byte b4 = bArr[i2 + 6];
        st.z0(65, (b4 >> 7) & 1);
        st.z0(20, (b4 >> 6) & 1);
        st.z0(19, (b4 >> 5) & 1);
        st.z0(18, (b4 >> 4) & 1);
        st.z0(21, b4 & 7);
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
