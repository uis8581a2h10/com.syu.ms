package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class lo extends nt {
    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        } else {
            this.f8513a.f8824a = null;
        }
        ot otVar = this.f8513a;
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 != 40) {
            if (b2 != 48) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        byte b3 = bArr[i2 + 2];
        st.z0(10, (b3 >> 7) & 1);
        st.z0(11, (b3 >> 6) & 1);
        st.z0(12, (b3 >> 5) & 1);
        st.z0(13, (b3 >> 3) & 1);
        st.z0(14, (b3 >> 2) & 1);
        byte b4 = bArr[i2 + 3];
        st.z0(18, (b4 >> 7) & 1);
        st.z0(19, (b4 >> 6) & 1);
        st.z0(20, (b4 >> 5) & 1);
        st.z0(21, (b4 >> 0) & 15);
        int i4 = i2 + 4;
        byte b5 = bArr[i4];
        int i5 = i2 + 5;
        byte b6 = bArr[i5];
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b5 = bArr[i5];
            b6 = bArr[i4];
        }
        if (b5 == 0) {
            st.z0(27, -2);
        } else if (b5 == 31) {
            st.z0(27, -3);
        } else if (b5 >= 1 && b5 <= 29) {
            st.z0(27, (b5 * 5) + 175);
        } else if (b5 < 32 || b5 > 35) {
            st.z0(27, -1);
        } else {
            st.z0(27, ((b5 - 32) * 5) + 160);
        }
        if (b6 == 0) {
            st.z0(28, -2);
        } else if (b6 == 31) {
            st.z0(28, -3);
        } else if (b6 >= 1 && b6 <= 29) {
            st.z0(28, (b6 * 5) + 175);
        } else if (b6 < 20 || b6 > 35) {
            st.z0(28, -1);
        } else {
            st.z0(28, ((b6 - 32) * 5) + 160);
        }
        byte b7 = bArr[i2 + 6];
        st.z0(65, (b7 >> 7) & 1);
        st.z0(16, (b7 >> 6) & 1);
        byte b8 = bArr[i2 + 7];
        if (b8 == 0) {
            st.z0(40, -2);
        } else if (b8 == 31) {
            st.z0(40, -3);
        } else if (b8 >= 1 && b8 <= 29) {
            st.z0(40, (b6 * 5) + 175);
        } else if (b8 < 20 || b8 > 35) {
            st.z0(40, -1);
        } else {
            st.z0(40, ((b6 - 32) * 5) + 160);
        }
        int i6 = i2 + 8;
        byte b9 = bArr[i6];
        st.z0(48, (b9 >> 7) & 1);
        st.z0(46, (b9 >> 6) & 1);
        st.z0(47, (b9 >> 5) & 1);
        st.z0(44, bArr[i6] & DhcpPacket.DHCP_DOMAIN_NAME);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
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
        if (i2 == 0 && iArr != null && iArr.length > 0) {
            z.k.s(227, 149, 2, iArr[0], iArr[1]);
        }
    }
}
