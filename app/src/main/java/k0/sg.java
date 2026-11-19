package k0;

import android.net.dhcp.DhcpPacket;

/* JADX INFO: loaded from: classes2.dex */
public class sg extends nt {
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
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 != 1) {
            if (b2 != 113) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        byte b5 = bArr[i2 + 4];
        st.z0(10, (b3 >> 7) & 1);
        st.z0(11, (b3 >> 6) & 1);
        st.z0(12, (b3 >> 5) & 1);
        st.z0(16, (b3 >> 4) & 1);
        st.z0(21, b4 & DhcpPacket.DHCP_DOMAIN_NAME);
        int i7 = (b4 >> 4) & 15;
        if (i7 == 1) {
            i4 = 1;
            i5 = 0;
            i6 = 0;
        } else if (i7 == 2) {
            i4 = 1;
            i6 = 1;
            i5 = 0;
        } else if (i7 == 3) {
            i6 = 1;
            i5 = 0;
            i4 = 0;
        } else if (i7 != 4) {
            if (i7 != 5) {
                i5 = 0;
                i4 = 0;
            } else {
                i5 = 1;
                i4 = 0;
            }
            i6 = i4;
        } else {
            i5 = 1;
            i6 = 1;
            i4 = 0;
        }
        st.z0(18, i5);
        st.z0(19, i4);
        st.z0(20, i6);
        st.z0(27, b5 & 255);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 97) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
