package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class go extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5756c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5757d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 2}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f5756c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f5757d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f5756c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f5755b = i4;
                    break;
                }
                i4++;
            }
            int i6 = b4 & 255;
            if (i6 == 1) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i6 == 0) {
                    int i7 = this.f5755b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f5755b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 != 33) {
            if (b2 != 36) {
                return;
            }
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 1) & 1);
                st.z0(2, (b5 >> 0) & 1);
            } else {
                st.z0(1, (b5 >> 0) & 1);
                st.z0(2, (b5 >> 1) & 1);
            }
            st.z0(4, (b5 >> 3) & 1);
            st.z0(3, (b5 >> 2) & 1);
            st.z0(5, (b5 >> 4) & 1);
            return;
        }
        byte b6 = bArr[i2 + 2];
        byte b7 = bArr[i2 + 3];
        int i8 = i2 + 4;
        byte b8 = bArr[i8];
        int i9 = i2 + 5;
        byte b9 = bArr[i9];
        byte b10 = bArr[i2 + 6];
        st.z0(10, (b6 >> 7) & 1);
        st.z0(11, (b6 >> 6) & 1);
        st.z0(12, (b6 >> 5) & 1);
        st.z0(62, (b6 >> 4) & 1);
        st.z0(13, (b6 >> 3) & 1);
        st.z0(16, (b6 >> 0) & 1);
        st.z0(18, (b7 >> 7) & 1);
        st.z0(19, (b7 >> 6) & 1);
        st.z0(20, (b7 >> 5) & 1);
        st.z0(21, b7 & DhcpPacket.DHCP_DOMAIN_NAME);
        st.z0(65, (b10 >> 7) & 1);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b8 = bArr[i9];
            b9 = bArr[i8];
        }
        st.z0(27, b8 & 255);
        st.z0(28, b9 & 255);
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
    }
}
