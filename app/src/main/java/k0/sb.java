package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class sb extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10170c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10171d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 2}, new int[]{4, 1}, new int[]{5, 3}, new int[]{6, 4}, new int[]{7, 13}, new int[]{8, 18}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10172e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10173f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f10174g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f10175h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10176i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f10177j = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(sb.this.f10175h);
            sb.this.f10173f = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            sb sbVar = sb.this;
            int i2 = sbVar.f10173f - 1;
            sbVar.f10173f = i2;
            if (i2 <= 0) {
                l0.b0.p0(sbVar.f10175h);
                sb.this.f10173f = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 2, 4, 0);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                sb sbVar = sb.this;
                int i2 = sbVar.f10176i + 1;
                sbVar.f10176i = i2;
                if (i2 >= 2) {
                    z.k.s(227, 144, 2, 36, 0);
                    sb.this.f10176i = 0;
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f10174g, 1);
        l0.b0.a(this.f10177j);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 20) {
            if (pt.a()) {
                if ((bArr[i2 + 2] & 128) != 0) {
                    st.b(1);
                    return;
                }
                st.b(0);
            }
            return;
        }
        if (b2 == 28) {
            if (pt.a()) {
                u0.d.R2(l0.c0.q1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.q1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.q1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.q1(bArr[i2 + 5] & 255));
                u0.d.D2(l0.c0.q1(bArr[i2 + 6] & 255));
                u0.d.E2(l0.c0.q1(bArr[i2 + 7] & 255));
                u0.d.F2(l0.c0.q1(bArr[i2 + 8] & 255));
                u0.d.G2(l0.c0.q1(bArr[i2 + 9] & 255));
                return;
            }
            return;
        }
        if (b2 == 36) {
            int i5 = i2 + 2;
            if ((bArr[i5] & 255) >= 128) {
                st.m(bArr[i5], 0, 128, true, 50);
                return;
            } else {
                st.i(bArr[i5], 0, false, 50);
                return;
            }
        }
        switch (b2) {
            case 3:
                byte b3 = bArr[i2 + 4];
                byte b4 = bArr[i2 + 5];
                byte b5 = bArr[i2 + 6];
                byte b6 = bArr[i2 + 7];
                byte b7 = bArr[i2 + 8];
                byte b8 = bArr[i2 + 9];
                int i6 = ((b3 & 255) * 256) + (b4 & 255);
                if (i6 >= 0 && i6 <= 4000) {
                    st.z0(8, i6);
                }
                int i7 = ((b5 & 255) * 256) + (b6 & 255);
                if (i7 >= 0 && i7 <= 4000) {
                    st.z0(9, i7);
                }
                int i8 = ((b7 & 255) * 256) + (b8 & 255);
                if (i8 >= 0 && i8 <= 4000) {
                    st.z0(10, i8);
                }
                if (pt.a()) {
                    byte b9 = bArr[i2 + 2];
                    int i9 = (bArr[i2 + 3] & 255) | ((b9 << 8) & 65280);
                    if ((b9 & 128) != 0) {
                        int i10 = ((~i9) + 1) & 65535;
                        i4 = 1000 - (!this.f10172e ? ((i10 / 2) * 10) + ((i10 % 2) * 5) : i10 * 10);
                    } else {
                        i4 = (!this.f10172e ? ((i9 / 2) * 10) + ((i9 % 2) * 5) : i9 * 10) + 1000;
                    }
                    u0.d.A3(i4);
                }
                break;
            case 4:
                byte b10 = bArr[i2 + 2];
                byte b11 = bArr[i2 + 4];
                byte b12 = bArr[i2 + 5];
                byte b13 = bArr[i2 + 6];
                st.z0(11, b10 & 255);
                st.z0(12, b11 & 255);
                int i11 = b12 & 255;
                st.z0(13, i11);
                st.z0(14, b13 & 255);
                if (pt.a()) {
                    if (i11 == 0) {
                        this.f10172e = false;
                    } else {
                        this.f10172e = true;
                    }
                }
                break;
            case 5:
                byte b14 = bArr[i2 + 2];
                byte b15 = bArr[i2 + 3];
                byte b16 = bArr[i2 + 4];
                byte b17 = bArr[i2 + 5];
                byte b18 = bArr[i2 + 6];
                st.z0(15, b14 & 255);
                st.z0(16, b15 & 255);
                st.z0(17, b16 & 255);
                st.z0(18, b17 & 255);
                st.z0(19, b18 & 255);
                break;
            case 6:
                if (pt.a()) {
                    byte b19 = bArr[i2 + 2];
                    byte b20 = bArr[i2 + 3];
                    this.f10170c = b19 & 255;
                    int i12 = 0;
                    while (true) {
                        iArr = this.f10171d;
                        if (i12 < iArr.length) {
                            int i13 = this.f10170c;
                            if (i13 != iArr[i12][0]) {
                                i12++;
                            } else if (i13 != 0) {
                                this.f10169b = i12;
                            }
                        }
                    }
                    if ((b20 & 255) == 0) {
                        int i14 = this.f10169b;
                        if (i14 < iArr.length && i14 != 255) {
                            l0.b0.l0(iArr[i14][1], 1);
                        }
                        this.f10169b = 255;
                    } else if (i12 < iArr.length) {
                        l0.b0.l0(iArr[i12][1], 0);
                    }
                }
                break;
            case 7:
                byte b21 = bArr[i2 + 2];
                byte b22 = bArr[i2 + 3];
                st.z0(20, (b21 >> 4) & 15);
                st.z0(21, b21 & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(22, b22 & 1);
                break;
            case 8:
                byte b23 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b23 >> 6) & 1);
                    st.z0(2, (b23 >> 7) & 1);
                    st.z0(3, (b23 >> 4) & 1);
                    st.z0(4, (b23 >> 5) & 1);
                } else {
                    st.z0(1, (b23 >> 7) & 1);
                    st.z0(2, (b23 >> 6) & 1);
                    st.z0(3, (b23 >> 5) & 1);
                    st.z0(4, (b23 >> 4) & 1);
                }
                st.z0(5, (b23 >> 3) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        l0.b0.p0(this.f10175h);
        u0.c.f17381m.d(this.f10174g);
        l0.b0.o0(this.f10177j);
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
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 4) {
                return;
            }
            z.k.s(227, 130, 5, iArr[0], a3(), iArr[2], iArr[3], iArr[4]);
            return;
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 4) {
                return;
            }
            z.k.s(227, 131, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            z.k.s(227, 133, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3 && iArr != null && iArr.length > 1) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        }
    }

    public final int a3() {
        int i2 = u0.b.N3;
        return 1;
    }
}
