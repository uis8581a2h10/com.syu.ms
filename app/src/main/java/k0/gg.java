package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class gg extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5686c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5687d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f5688e = {new int[]{10, 29}, new int[]{50, 31}, new int[]{51, 30}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        if (pt.f9195c == 2) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 1;
            otVar.f8829f = 0;
            otVar.f8830g = 0;
        }
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        this.f8513a.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f5686c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f5688e;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f5686c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f5685b = i4;
                    break;
                }
                i4++;
            }
            int i6 = this.f5686c;
            if (i6 == 50) {
                for (int i7 = 0; i7 < (b4 & 255); i7++) {
                    l0.b0.l0(31, 0);
                }
                l0.b0.l0(31, 1);
            }
            if (i6 == 51) {
                for (int i8 = 0; i8 < (b4 & 255); i8++) {
                    l0.b0.l0(30, 0);
                }
                l0.b0.l0(30, 1);
                return;
            }
            int i9 = b4 & 255;
            if (i9 == 1) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i9 != 0 || i4 > iArr.length) {
                    return;
                }
                l0.b0.l0(iArr[this.f5685b][1], 1);
                return;
            }
        }
        if (b2 == 4) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 6) & 1);
                st.z0(2, (b5 >> 7) & 1);
            } else {
                st.z0(1, (b5 >> 7) & 1);
                st.z0(2, (b5 >> 6) & 1);
            }
            st.z0(3, (b5 >> 5) & 1);
            st.z0(4, (b5 >> 4) & 1);
            st.z0(5, (b5 >> 3) & 1);
            st.z0(0, (b5 >> 2) & 1);
            return;
        }
        if (b2 == 28) {
            u0.d.R2(a3(bArr[i2 + 3] & 255));
            int i10 = i2 + 4;
            u0.d.S2(a3(bArr[i10] & 255));
            u0.d.T2(a3(bArr[i10] & 255));
            u0.d.U2(a3(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 == 50) {
            byte b6 = bArr[i2 + 2];
            byte b7 = bArr[i2 + 3];
            byte b8 = bArr[i2 + 4];
            byte b9 = bArr[i2 + 5];
            byte b10 = bArr[i2 + 6];
            byte b11 = bArr[i2 + 7];
            byte b12 = bArr[i2 + 8];
            byte b13 = bArr[i2 + 9];
            st.z0(7, (b6 >> 7) & 1);
            st.z0(10, ((b6 << 8) & 65280) | (b7 & 255));
            st.z0(11, ((b8 << 8) & 65280) | (b9 & 255));
            st.z0(12, ((b11 << 8) & 65280) | (b10 & 255));
            st.z0(13, (b13 & 255) | ((b12 << 8) & 65280));
            return;
        }
        if (b2 == 113) {
            int i11 = i2 + 4;
            bArr[i11] = (byte) st.c(bArr[i11] & 255);
            int i12 = i2 + 5;
            bArr[i12] = (byte) st.c(bArr[i12] & 255);
            int i13 = i2 + 6;
            bArr[i13] = (byte) st.c(bArr[i13] & 255);
            st.M(new String(bArr, i2 + 2, i3 - 3));
            return;
        }
        if (b2 == 37) {
            st.y0(27, new String(bArr, i2 + 4, 8));
            st.y0(28, new String(bArr, i2 + 12, 8));
            st.y0(29, new String(bArr, i2 + 20, 8));
            st.y0(30, new String(bArr, i2 + 28, 8));
            st.y0(31, new String(bArr, i2 + 36, 8));
            st.y0(32, new String(bArr, i2 + 44, 8));
            st.z0(33, bArr[i2 + 2] & 255);
            return;
        }
        if (b2 == 38) {
            st.z0(34, bArr[i2 + 2] & 255);
            st.y0(35, new String(bArr, i2 + 3, 16));
            st.y0(36, new String(bArr, i2 + 19, 16));
            st.y0(37, new String(bArr, i2 + 35, 16));
            return;
        }
        switch (b2) {
            case 31:
                st.z0(7, bArr[i2 + 2] & 255);
                st.z0(8, bArr[i2 + 3] & 255);
                st.z0(9, bArr[i2 + 4] & 255);
                st.z0(10, bArr[i2 + 5] & 255);
                st.z0(11, bArr[i2 + 6] & 255);
                break;
            case 32:
                int i14 = i2 + 2;
                st.z0(12, bArr[i14] & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(13, (bArr[i14] >> 4) & 1);
                st.z0(14, (bArr[i14] >> 5) & 1);
                st.z0(15, (bArr[i14] >> 6) & 1);
                st.z0(16, (bArr[i14] >> 7) & 1);
                break;
            case 33:
                st.z0(16, bArr[i2 + 2] & 255);
                st.z0(17, (((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 4] & 255)) & 65535);
                st.z0(18, bArr[i2 + 5] & 255);
                int i15 = i2 + 6;
                st.z0(19, (bArr[i15] >> 7) & 1);
                st.z0(20, (bArr[i15] >> 6) & 1);
                break;
            case 34:
                st.z0(21, bArr[i2 + 2] & 255);
                st.z0(22, bArr[i2 + 3] & 255);
                st.z0(23, (((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255)) & 65535);
                st.z0(24, st.c(bArr[i2 + 6] & 255));
                st.z0(25, st.c(bArr[i2 + 7] & 255));
                st.z0(26, st.c(bArr[i2 + 8] & 255));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 23) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1 && T2(iArr, 1)) {
            z.k.s(227, 129, 1, iArr[0]);
        }
    }

    public final int a3(int i2) {
        if (i2 == 1) {
            return 9;
        }
        if (i2 == 2) {
            return 6;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 0;
        }
        return 3;
    }
}
