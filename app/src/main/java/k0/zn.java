package k0;

import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class zn extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12967b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12970e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12968c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12969d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 30}, new int[]{6, 31}, new int[]{7, 29}, new int[]{8, 0}, new int[]{10, 54}, new int[]{11, 53}, new int[]{15, 6}, new int[]{16, 25}, new int[]{17, 1}, new int[]{18, 34}, new int[]{19, 35}, new int[]{20, 32}, new int[]{21, 33}, new int[]{26, 18}, new int[]{27, 2}, new int[]{29, 38}, new int[]{49, 40}, new int[]{50, 41}, new int[]{51, 42}, new int[]{52, 43}, new int[]{53, 44}, new int[]{54, 45}, new int[]{63, 13}, new int[]{66, 72}, new int[]{67, 71}, new int[]{68, 81}, new int[]{69, 80}, new int[]{72, 55}, new int[]{75, 1}, new int[]{76, 1}, new int[]{77, 5}, new int[]{78, 4}, new int[]{79, 3}, new int[]{80, 64}, new int[]{81, 53}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12971f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f12972g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{21, 6}, new int[]{22, 29}, new int[]{23, 12}, new int[]{24, 13}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f12973h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12974i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f12975j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f12976k = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            z.k.s(227, 152, 3, (byte) (((i2 << 7) | ((byte) time.hour)) & 255), (byte) time.minute, (byte) time.second);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(zn.this.f12976k);
            zn.this.f12974i = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zn znVar = zn.this;
            int i2 = znVar.f12974i - 1;
            znVar.f12974i = i2;
            if (i2 <= 0) {
                l0.b0.p0(znVar.f12976k);
                zn.this.f12974i = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            switch (pt.f9191a) {
                case 12452293:
                    z.k.s(227, 226, 1, 4);
                    break;
                case 12911044:
                    z.k.s(227, 226, 1, 1);
                    break;
                case 12976580:
                    z.k.s(227, 226, 1, 2);
                    break;
                case 13042116:
                    z.k.s(227, 226, 1, 3);
                    break;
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
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 1;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f12975j, 1);
        st.A(this.f12973h);
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        byte b2 = bArr[i2];
        if (b2 == 16) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f12968c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f12969d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f12968c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f12967b = i4;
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
                    int i7 = this.f12967b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f12967b = 255;
                }
                return;
            }
        }
        if (b2 == 41) {
            st.m(bArr[i2 + 2], 0, 64, true, 64);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 115) {
            st.z0(98, bArr[i2 + 2]);
            st.z0(99, bArr[i2 + 3]);
            st.z0(100, bArr[i2 + 4]);
            st.z0(101, bArr[i2 + 5]);
            st.z0(102, bArr[i2 + 6]);
            int i8 = i2 + 7;
            st.z0(103, (bArr[i8] >> 3) & 1);
            st.z0(104, (bArr[i8] >> 0) & 7);
            st.z0(105, bArr[i2 + 8]);
            st.z0(106, bArr[i2 + 9]);
            return;
        }
        switch (b2) {
            case 32:
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                this.f12971f = b5 & 255;
                int i9 = 0;
                while (true) {
                    iArr2 = this.f12972g;
                    if (i9 < iArr2.length) {
                        int i10 = this.f12971f;
                        if (i10 != iArr2[i9][0]) {
                            i9++;
                        } else if (i10 != 0) {
                            this.f12970e = i9;
                        }
                    }
                }
                int i11 = b6 & 255;
                if (i11 != 1) {
                    if (i11 == 0) {
                        int i12 = this.f12970e;
                        if (i12 < iArr2.length && i12 != 255) {
                            l0.b0.l0(iArr2[i12][1], 1);
                        }
                        this.f12970e = 255;
                    }
                } else if (i9 < iArr2.length) {
                    l0.b0.l0(iArr2[i9][1], 0);
                }
                break;
            case 33:
                int i13 = i2 + 2;
                st.z0(10, (bArr[i13] >> 7) & 1);
                st.z0(11, (bArr[i13] >> 6) & 1);
                st.z0(12, (bArr[i13] >> 5) & 1);
                st.z0(13, (bArr[i13] >> 4) & 1);
                st.z0(26, (bArr[i13] >> 3) & 1);
                st.z0(14, (bArr[i13] >> 2) & 1);
                st.z0(15, (bArr[i13] >> 0) & 1);
                int i14 = i2 + 3;
                st.z0(18, (bArr[i14] >> 7) & 1);
                st.z0(19, (bArr[i14] >> 6) & 1);
                st.z0(20, (bArr[i14] >> 5) & 1);
                st.z0(23, (bArr[i14] >> 4) & 1);
                st.z0(24, (bArr[i14] >> 3) & 1);
                st.z0(21, (bArr[i14] >> 0) & 7);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    int i15 = i2 + 4;
                    int i16 = bArr[i15] & 255;
                    if (i16 == 0) {
                        st.z0(28, -2);
                    } else if (i16 != 30) {
                        st.z0(28, bArr[i15] & 255);
                    } else {
                        st.z0(28, -3);
                    }
                    int i17 = i2 + 5;
                    int i18 = bArr[i17] & 255;
                    if (i18 == 0) {
                        st.z0(27, -2);
                    } else if (i18 != 30) {
                        st.z0(27, bArr[i17] & 255);
                    } else {
                        st.z0(27, -3);
                    }
                } else {
                    int i19 = i2 + 4;
                    int i20 = bArr[i19] & 255;
                    if (i20 == 0) {
                        st.z0(27, -2);
                    } else if (i20 != 30) {
                        st.z0(27, bArr[i19] & 255);
                    } else {
                        st.z0(27, -3);
                    }
                    int i21 = i2 + 5;
                    int i22 = bArr[i21] & 255;
                    if (i22 == 0) {
                        st.z0(28, -2);
                    } else if (i22 != 30) {
                        st.z0(28, bArr[i21] & 255);
                    } else {
                        st.z0(28, -3);
                    }
                }
                int i23 = i2 + 6;
                st.z0(38, (bArr[i23] >> 3) & 1);
                st.z0(16, (bArr[i23] >> 2) & 1);
                break;
            case 34:
                u0.d.R2(l0.c0.l1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.l1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.l1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.l1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i24 = i2 + 2;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 3;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 4;
                int i29 = bArr[i28] & 255;
                int i30 = i2 + 5;
                int i31 = bArr[i30] & 255;
                if (i25 == 0 && i27 == 0 && i29 == 0 && i31 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i25 || l0.c0.f13058h != i27 || l0.c0.f13059i != i29 || l0.c0.f13060j != i31) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i25;
                l0.c0.f13058h = i27;
                l0.c0.f13059i = i29;
                l0.c0.f13060j = i31;
                u0.d.D2(l0.c0.l1(bArr[i24] & 255));
                u0.d.E2(l0.c0.l1(bArr[i26] & 255));
                u0.d.F2(l0.c0.l1(bArr[i28] & 255));
                u0.d.G2(l0.c0.l1(bArr[i30] & 255));
                break;
            case 36:
                byte b7 = bArr[i2 + 3];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b7 >> 1) & 1);
                    st.z0(2, (b7 >> 0) & 1);
                } else {
                    st.z0(1, (b7 >> 0) & 1);
                    st.z0(2, (b7 >> 1) & 1);
                }
                st.z0(3, (b7 >> 2) & 1);
                st.z0(4, (b7 >> 3) & 1);
                st.z0(5, (b7 >> 4) & 1);
                st.z0(0, (b7 >> 5) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f12975j);
        l0.b0.p0(this.f12976k);
        st.r0(this.f12973h);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 107) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, -125, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, -112, 1, iArr[0]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, -96, 2, iArr[0], iArr[1]);
        }
    }
}
