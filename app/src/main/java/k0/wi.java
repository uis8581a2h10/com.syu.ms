package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class wi extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11747c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11748d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 18}, new int[]{11, 3}, new int[]{12, 4}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f11749e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 129, 1, u0.b.f17301a0);
            z.k.s(227, 144, 1, 35);
            z.k.s(227, 144, 1, 36);
            z.k.s(227, 144, 1, 40);
            z.k.s(227, 144, 1, 48);
            z.k.s(227, 144, 1, 104);
            z.k.s(227, 144, 1, 106);
            z.k.s(227, 144, 1, 127);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8829f = 1;
        otVar.f8828e = 1;
        otVar.f8838o = 1;
        otVar.f8831h = 2;
        u0.c.f17381m.a(this.f11749e, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f11747c = b3 & 255;
            int i8 = 0;
            while (true) {
                iArr = this.f11748d;
                if (i8 >= iArr.length) {
                    break;
                }
                int i9 = this.f11747c;
                if (i9 == iArr[i8][0]) {
                    if (i9 == 0) {
                        break;
                    }
                    this.f11746b = i8;
                    break;
                }
                i8++;
            }
            if ((b4 & 255) != 0) {
                if (i8 < iArr.length) {
                    l0.b0.l0(iArr[i8][1], 0);
                    return;
                }
                return;
            } else {
                int i10 = this.f11746b;
                if (i10 < iArr.length && i10 != 255) {
                    l0.b0.l0(iArr[i10][1], 1);
                }
                this.f11746b = 255;
                return;
            }
        }
        if (b2 == 40) {
            byte b5 = bArr[i2 + 2];
            st.z0(5, (b5 >> 3) & 1);
            st.z0(4, (b5 >> 5) & 1);
            st.z0(3, (b5 >> 4) & 1);
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 7) & 1);
                st.z0(2, (b5 >> 6) & 1);
                return;
            } else {
                st.z0(1, (b5 >> 6) & 1);
                st.z0(2, (b5 >> 7) & 1);
                return;
            }
        }
        if (b2 == 48) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 5600);
            return;
        }
        if (b2 == 104) {
            st.z0(1032, ((bArr[i2 + 2] << 0) & 255) | ((bArr[i2 + 3] << 8) & 65280));
            return;
        }
        if (b2 == 106) {
            st.z0(1031, ((bArr[i2 + 2] << 0) & 255) | ((bArr[i2 + 3] << 8) & 65280));
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 35) {
            if (b2 != 36) {
                return;
            }
            byte b6 = bArr[i2 + 3];
            byte b7 = bArr[i2 + 4];
            byte b8 = bArr[i2 + 5];
            byte b9 = bArr[i2 + 6];
            u0.d.R2(l0.c0.E0(b6));
            u0.d.S2(l0.c0.E0(b7));
            u0.d.T2(l0.c0.E0(b8));
            u0.d.U2(l0.c0.E0(b9));
            return;
        }
        byte b10 = bArr[i2 + 2];
        byte b11 = bArr[i2 + 3];
        byte b12 = bArr[i2 + 4];
        byte b13 = bArr[i2 + 5];
        st.z0(10, (b10 >> 7) & 1);
        st.z0(11, (b10 >> 6) & 1);
        st.z0(12, (b10 >> 5) & 1);
        st.z0(13, (b10 >> 3) & 1);
        st.z0(16, (b10 >> 1) & 1);
        int i11 = b11 & DhcpPacket.DHCP_DOMAIN_NAME;
        if (i11 != 1) {
            if (i11 == 2) {
                i4 = 0;
                i6 = 1;
            } else if (i11 == 3) {
                i4 = 0;
                i6 = 0;
                i5 = 1;
            } else if (i11 == 4) {
                i6 = 0;
                i4 = 1;
                i5 = 1;
            } else if (i11 != 5) {
                i4 = 0;
                i6 = 0;
            } else {
                i6 = 0;
                i5 = 0;
                i4 = 1;
            }
            i5 = i6;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 1;
        }
        int[] iArr2 = new int[1];
        iArr2[0] = b11 == 5 ? 1 : 0;
        st.z0(65, iArr2);
        st.z0(18, i4);
        st.z0(19, i6);
        st.z0(20, i5);
        st.z0(21, b12 & DhcpPacket.DHCP_DOMAIN_NAME);
        int i12 = b13 & 255;
        if (i12 == 0) {
            i7 = -2;
        } else if (i12 != 30) {
            i7 = (i12 <= 0 || i12 >= 30) ? -1 : ((b13 - 1) * 5) + 160;
        } else {
            i7 = -3;
        }
        st.z0(27, i7);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11749e);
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
        if (i2 != 1003) {
            return;
        }
        z.k.s(227, 140, 1, 1);
        a.i.a0(150L);
        z.k.s(227, 140, 1, 0);
    }
}
