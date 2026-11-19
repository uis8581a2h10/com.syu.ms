package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class vp extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11473c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11474d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 5}, new int[]{9, 6}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f11475e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f11476f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11477g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f11478h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f11479i = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.L();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (pt.f9191a) {
                case 8520134:
                    z.k.s(227, 226, 1, 0);
                    break;
                case 8585670:
                    z.k.s(227, 226, 1, 1);
                    break;
                case 8651206:
                    z.k.s(227, 226, 1, 2);
                    break;
                case 8716742:
                    z.k.s(227, 226, 1, 5);
                    break;
                case 8782278:
                case 8847814:
                    z.k.s(227, 226, 1, 3);
                    break;
                case 8913350:
                    z.k.s(227, 226, 1, 4);
                    break;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(vp.this.f11479i);
            vp.this.f11477g = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            vp vpVar = vp.this;
            int i2 = vpVar.f11477g - 1;
            vpVar.f11477g = i2;
            if (i2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(vpVar.f11479i);
                vp.this.f11477g = 5;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f11478h, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8835l = 0;
        st.A(this.f11475e);
        st.A(this.f11476f);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f11473c = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f11474d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f11473c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f11472b = i7;
                    break;
                }
                i7++;
            }
            int i9 = b4 & 255;
            if (i9 == 1) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                if (i9 == 0) {
                    int i10 = this.f11472b;
                    if (i10 < iArr.length && i10 != 255) {
                        l0.b0.l0(iArr[i10][1], 1);
                    }
                    this.f11472b = 255;
                }
                return;
            }
        }
        if (b2 == 36) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b5 >> 6) & 1);
                st.z0(1, (b5 >> 7) & 1);
            } else {
                st.z0(2, (b5 >> 7) & 1);
                st.z0(1, (b5 >> 6) & 1);
            }
            st.z0(4, (b5 >> 5) & 1);
            st.z0(3, (b5 >> 4) & 1);
            st.z0(5, (b5 >> 3) & 1);
            return;
        }
        if (b2 == 125) {
            int i11 = bArr[i2 + 2] & 255;
            if (i11 != 1) {
                if (i11 != 3) {
                    return;
                }
                int i12 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i12);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i12}, null, null);
                return;
            }
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i13 = i2 + 3;
                l0.c0.b((bArr[i13] >> 3) & 1, (bArr[i13] >> 4) & 1, 0);
                return;
            } else {
                int i14 = i2 + 3;
                l0.c0.a((bArr[i14] >> 3) & 1, (bArr[i14] >> 4) & 1, 0);
                return;
            }
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 39:
                st.z0(98, bArr[i2 + 2] & 255);
                int i15 = i2 + 3;
                st.z0(99, (bArr[i15] >> 1) & 1);
                st.z0(100, (bArr[i15] >> 0) & 1);
                break;
            case 40:
                int i16 = i2 + 2;
                st.z0(10, (bArr[i16] >> 7) & 1);
                st.z0(11, (bArr[i16] >> 6) & 1);
                st.z0(12, (bArr[i16] >> 5) & 1);
                st.z0(13, (bArr[i16] >> 4) & 1);
                st.z0(15, (bArr[i16] >> 1) & 1);
                st.z0(52, (bArr[i16] >> 0) & 1);
                int i17 = i2 + 3;
                int i18 = (bArr[i17] >> 4) & 15;
                if (i18 != 1) {
                    if (i18 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i18 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i18 == 4) {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    } else if (i18 != 5) {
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
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                st.z0(21, bArr[i17] & DhcpPacket.DHCP_DOMAIN_NAME);
                int i19 = bArr[i2 + 4] & 255;
                if (i19 == 0) {
                    st.z0(27, -2);
                } else if (i19 == 30) {
                    st.z0(27, -3);
                } else if (i19 < 1 || i19 > 29) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, (i19 * 5) + 170);
                }
                int i20 = bArr[i2 + 5] & 255;
                if (i20 == 254 || i20 == 255 || i20 == 0) {
                    u0.d.A3(0);
                } else {
                    u0.d.A3((i20 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                }
                break;
            case 41:
                st.i(bArr[i2 + 2], bArr[i2 + 3], false, 7800);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11478h);
        l0.b0.p0(this.f11479i);
        st.r0(this.f11475e);
        st.r0(this.f11476f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 101) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 117, 2, iArr[0], iArr[1]);
        }
    }
}
