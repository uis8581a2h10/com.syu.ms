package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class hf extends nt {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f5980i = 255;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5982c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5983d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{19, 3}, new int[]{20, 4}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f5984e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f5985f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f5986g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f5987h = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = hf.f5980i;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13 && hf.f5980i == 13) {
                    z.k.s(227, 132, 2, 48, 5);
                }
                hf.f5980i = u0.b.D;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(hf.this.f5987h);
            hf.this.f5985f = (byte) 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hf hfVar = hf.this;
            byte b2 = (byte) (hfVar.f5985f - 1);
            hfVar.f5985f = b2;
            if (b2 <= 0) {
                l0.b0.p0(hfVar.f5987h);
                hf.this.f5985f = (byte) 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            int i2 = pt.f9195c;
            if (i2 == 29 || i2 == 118) {
                z.k.s(227, 132, 2, 8, u0.b.f17301a0);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f5986g, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 1;
        int i2 = pt.f9195c;
        if (i2 == 28) {
            otVar.f8824a = null;
            otVar.f8828e = 1;
            otVar.f8829f = 1;
            otVar.f8830g = 0;
            otVar.f8832i = 0;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            otVar.f8835l = 0;
            z.k.s(227, 226, 1, 48);
            return;
        }
        if (i2 == 29) {
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 1;
            otVar.f8829f = 1;
            otVar.f8830g = 0;
            otVar.f8832i = 0;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            otVar.f8835l = 0;
            z.k.s(227, 226, 1, 49);
            return;
        }
        if (i2 != 117) {
            if (i2 != 118) {
                return;
            }
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 1;
            otVar.f8829f = 1;
            otVar.f8830g = 0;
            otVar.f8835l = 1;
            if (App.c().getResources().getConfiguration().orientation == 1) {
                this.f8513a.f8832i = 0;
            } else {
                this.f8513a.f8832i = 1;
            }
            ot otVar2 = this.f8513a;
            otVar2.f8825b = 0;
            otVar2.f8826c = 0;
            otVar2.f8827d = 0;
            otVar2.f8840q = 1;
            z.k.s(227, 226, 1, 65);
            u0.c.f17369a.a(this.f5984e, 1);
            return;
        }
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8835l = 1;
        otVar.f8830g = 0;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            ot otVar3 = this.f8513a;
            otVar3.f8824a = new String[]{"com.syu.canbus"};
            otVar3.f8832i = 0;
        } else {
            this.f8513a.f8832i = 1;
        }
        ot otVar4 = this.f8513a;
        otVar4.f8825b = 0;
        otVar4.f8826c = 0;
        otVar4.f8827d = 0;
        otVar4.f8840q = 1;
        z.k.s(227, 226, 1, 64);
        u0.c.f17369a.a(this.f5984e, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 29) {
            u0.d.D2(l0.c0.E0(bArr[i2 + 2] & 255));
            u0.d.E2(l0.c0.E0(bArr[i2 + 3] & 255));
            u0.d.F2(l0.c0.E0(bArr[i2 + 4] & 255));
            u0.d.G2(l0.c0.E0(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 == 30) {
            u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f5982c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f5983d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f5982c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f5981b = i4;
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
                    int i7 = this.f5981b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f5981b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 36) {
            int i8 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i8 >> 6) & 1);
                st.z0(1, (i8 >> 7) & 1);
            } else {
                st.z0(2, (i8 >> 7) & 1);
                st.z0(1, (i8 >> 6) & 1);
            }
            st.z0(4, (i8 >> 5) & 1);
            st.z0(3, (i8 >> 4) & 1);
            st.z0(5, (i8 >> 3) & 1);
            return;
        }
        if (b2 == 80) {
            st.z0(1032, (bArr[i2 + 2] & 255) | ((bArr[i2 + 3] << 8) & 65280));
            return;
        }
        if (b2 == 101) {
            int i9 = i2 + 2;
            st.z0(139, (bArr[i9] >> 0) & 1);
            st.z0(140, (bArr[i9] >> 1) & 1);
            st.z0(141, (bArr[i2 + 3] >> 4) & 15);
            int i10 = i2 + 4;
            st.z0(142, (bArr[i10] >> 4) & 15);
            st.z0(143, (bArr[i10] >> 0) & 15);
            st.z0(144, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(145, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(146, bArr[i2 + 9] & 255);
            st.z0(147, bArr[i2 + 10] & 255);
            st.z0(148, bArr[i2 + 11] & 255);
            st.z0(149, bArr[i2 + 12] & 255);
            st.z0(150, bArr[i2 + 13] & 255);
            st.z0(151, bArr[i2 + 14] & 255);
            return;
        }
        if (b2 == 40) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            byte b7 = bArr[i2 + 4];
            byte b8 = bArr[i2 + 5];
            byte b9 = bArr[i2 + 6];
            st.z0(10, (b5 >> 7) & 1);
            st.z0(11, (b5 >> 6) & 1);
            st.z0(12, (b5 >> 5) & 1);
            st.z0(13, (b5 >> 3) & 1);
            st.z0(14, (b5 >> 2) & 1);
            st.z0(15, (b5 >> 1) & 1);
            st.z0(18, (b6 >> 7) & 1);
            st.z0(19, (b6 >> 6) & 1);
            st.z0(20, (b6 >> 5) & 1);
            st.z0(21, b6 & DhcpPacket.DHCP_DOMAIN_NAME);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                int i11 = b8 & 255;
                if (b8 == 0) {
                    st.z0(27, -2);
                } else if (b8 == 31) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i11);
                }
                int i12 = b7 & 255;
                if (b7 == 0) {
                    st.z0(28, -2);
                } else if (b7 == 31) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i12);
                }
            } else {
                int i13 = b7 & 255;
                if (b7 == 0) {
                    st.z0(27, -2);
                } else if (b7 == 31) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i13);
                }
                int i14 = b8 & 255;
                if (b8 == 0) {
                    st.z0(28, -2);
                } else if (b8 == 31) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i14);
                }
            }
            st.z0(33, (b9 >> 7) & 1);
            st.z0(16, (b9 >> 6) & 1);
            st.z0(54, (b9 >> 5) & 1);
            st.z0(37, (b9 >> 0) & 1);
            int i15 = (bArr[i2 + 7] & 255) * 5;
            u0.d.A3(i15 < 400 ? 1000 - (400 - i15) : (i15 - 400) + 1000);
            return;
        }
        if (b2 == 41) {
            st.k(bArr[i2 + 2], bArr[i2 + 3], false, 380);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 49) {
            int i16 = i2 + 2;
            st.z0(153, (bArr[i16] >> 4) & 15);
            st.z0(154, (bArr[i16] >> 0) & 15);
            int i17 = i2 + 3;
            st.z0(155, (bArr[i17] >> 4) & 15);
            st.z0(156, (bArr[i17] >> 0) & 15);
            int i18 = i2 + 4;
            st.z0(157, (bArr[i18] >> 4) & 15);
            st.z0(158, (bArr[i18] >> 0) & 15);
            int i19 = i2 + 5;
            st.z0(159, (bArr[i19] >> 0) & 255);
            st.z0(160, (bArr[i19] >> 0) & 1);
            return;
        }
        if (b2 == 97) {
            int i20 = i2 + 2;
            st.z0(100, (bArr[i20] >> 0) & 1);
            st.z0(101, (bArr[i20] >> 1) & 1);
            st.z0(102, (bArr[i20] >> 2) & 1);
            st.z0(103, (bArr[i20] >> 3) & 1);
            st.z0(104, (bArr[i20] >> 4) & 1);
            st.z0(105, (bArr[i20] >> 5) & 1);
            st.z0(106, (bArr[i2 + 3] >> 4) & 15);
            st.z0(107, (bArr[i2 + 4] >> 0) & 15);
            int i21 = i2 + 5;
            st.z0(108, (bArr[i21] >> 0) & 1);
            st.z0(109, (bArr[i21] >> 1) & 1);
            st.z0(110, (bArr[i21] >> 2) & 1);
            st.z0(111, (bArr[i21] >> 3) & 1);
            st.z0(112, (bArr[i21] >> 4) & 1);
            st.z0(113, (bArr[i21] >> 5) & 1);
            return;
        }
        if (b2 != 98) {
            return;
        }
        int i22 = i2 + 2;
        st.z0(152, bArr[i22] & 255);
        byte b10 = bArr[i22];
        if (b10 != 1) {
            if (b10 != 2) {
                return;
            }
            int i23 = i2 + 5;
            st.z0(114, (bArr[i23] >> 4) & 15);
            st.z0(115, (bArr[i23] >> 0) & 15);
            st.z0(116, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
            st.z0(117, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 8] & 255));
            st.z0(118, bArr[i2 + 10] & 255);
            st.z0(119, bArr[i2 + 11] & 255);
            st.z0(120, bArr[i2 + 12] & 255);
            st.z0(121, bArr[i2 + 13] & 255);
            st.z0(122, bArr[i2 + 14] & 255);
            st.z0(123, bArr[i2 + 15] & 255);
            return;
        }
        int i24 = i2 + 3;
        if (bArr[i24] == 0) {
            st.z0(126, bArr[i2 + 4] & 255);
            int i25 = i2 + 5;
            st.z0(127, (bArr[i25] >> 7) & 1);
            st.z0(128, (bArr[i25] >> 5) & 1);
            st.z0(129, (bArr[i25] >> 0) & 15);
            st.z0(130, (bArr[i2 + 6] & 255) | ((bArr[i2 + 7] << 8) & 65280));
            return;
        }
        if (bArr[i24] == 1) {
            st.z0(131, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(132, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(133, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 9] & 255));
            st.z0(134, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 11] & 255));
            st.z0(135, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 13] & 255));
            st.z0(136, (bArr[i2 + 15] & 255) | ((bArr[i2 + 16] << 8) & 65280));
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f5986g);
        l0.b0.p0(this.f5987h);
        u0.c.f17369a.d(this.f5984e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 161) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 132, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        }
    }
}
