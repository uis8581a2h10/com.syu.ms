package k0;

import android.os.SystemProperties;
import android.text.format.Time;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class rn extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9915c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9916d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9917e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f9918f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f9919g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f9920h = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rn rnVar = rn.this;
            int i2 = rnVar.f9917e;
            int i3 = u0.b.f17342o;
            if (i2 != i3) {
                rnVar.f9917e = i3;
                if (i3 == 1) {
                    a.f.p().t(LogType.CANBUS, "DataSound.sCmd.appId = APP_ID_AUX");
                    y0.f.f18029b.a(5);
                    return;
                }
                a.f.p().t(LogType.CANBUS, "DataSound.sCmd.appId = " + u0.b.D);
                y0.f.f18029b.a(u0.b.D);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rn.this.a3();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -90, 6, time.year - 1985, time.month + 1, time.monthDay, time.hour, time.minute, time.second);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8831h = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.z(this.f9920h);
        st.z(this.f9919g);
        st.z(this.f9918f);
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
            this.f9915c = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f9916d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f9915c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f9914b = i7;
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
                    int i10 = this.f9914b;
                    if (i10 < iArr.length && i10 != 255) {
                        l0.b0.l0(iArr[i10][1], 1);
                    }
                    this.f9914b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 33) {
            st.z0(21, bArr[i2 + 2] & 255);
            int i11 = i2 + 3;
            int i12 = bArr[i11] & 255;
            if (i12 == 0) {
                st.z0(28, -2);
            } else if (i12 != 255) {
                st.z0(28, bArr[i11] & 2550);
            } else {
                st.z0(28, -3);
            }
            byte b5 = bArr[i2 + 5];
            if (b5 != 1) {
                if (b5 == 2) {
                    i4 = 0;
                    i6 = 1;
                } else if (b5 == 3) {
                    i4 = 0;
                    i6 = 0;
                    i5 = 1;
                } else if (b5 == 4) {
                    i6 = 0;
                    i4 = 1;
                    i5 = 1;
                } else if (b5 != 5) {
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
            int i13 = i2 + 6;
            st.z0(10, (bArr[i13] >> 7) & 1);
            st.z0(11, (bArr[i13] >> 6) & 1);
            st.z0(13, (bArr[i13] >> 5) & 1);
            st.z0(15, (bArr[i13] >> 4) & 1);
            st.z0(12, (bArr[i13] >> 3) & 1);
            return;
        }
        if (b2 == 36) {
            byte b6 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b6 >> 7) & 1);
                st.z0(2, (b6 >> 6) & 1);
            } else {
                st.z0(1, (b6 >> 6) & 1);
                st.z0(2, (b6 >> 7) & 1);
            }
            st.z0(3, (b6 >> 4) & 1);
            st.z0(4, (b6 >> 5) & 1);
            st.z0(5, (b6 >> 3) & 1);
            return;
        }
        if (b2 != 125) {
            if (b2 != 127) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        int i14 = bArr[i2 + 2] & 255;
        if (i14 == 1) {
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i15 = i2 + 3;
                l0.c0.b((bArr[i15] >> 3) & 1, (bArr[i15] >> 4) & 1, 0);
                return;
            } else {
                int i16 = i2 + 3;
                l0.c0.a((bArr[i16] >> 3) & 1, (bArr[i16] >> 4) & 1, 0);
                return;
            }
        }
        if (i14 == 3) {
            int i17 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
            st.z0(1031, i17);
            o1.x.C(pt.f9201f, 1049, new int[]{1, i17}, null, null);
            return;
        }
        if (i14 != 5) {
            if (i14 != 8) {
                return;
            }
            st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
            return;
        }
        int i18 = bArr[i2 + 3] & 255;
        if (pt.W == 0) {
            st.z0(2, (i18 >> 7) & 1);
            st.z0(1, (i18 >> 6) & 1);
        } else {
            st.z0(2, (i18 >> 6) & 1);
            st.z0(1, (i18 >> 7) & 1);
        }
        st.z0(4, (i18 >> 5) & 1);
        st.z0(3, (i18 >> 4) & 1);
        st.z0(5, (i18 >> 3) & 1);
        st.z0(0, (i18 >> 2) & 1);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.q0(this.f9920h);
        st.q0(this.f9919g);
        st.q0(this.f9918f);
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

    public final void a3() {
        int[] iArr = new int[10];
        int i2 = 0;
        iArr[0] = 192;
        iArr[1] = 8;
        int i3 = u0.b.D;
        if (i3 == 1) {
            iArr[2] = 1;
            int i4 = w0.d.f17791h;
            if (i4 == 65536) {
                iArr[3] = 0;
            } else if (i4 == 65537) {
                iArr[3] = 1;
            } else if (i4 == 65538) {
                iArr[3] = 2;
            } else if (i4 == 0) {
                iArr[3] = 16;
            } else if (i4 == 1) {
                iArr[3] = 17;
            }
            int i5 = w0.d.f17792i;
            iArr[5] = (i5 >> 8) & 255;
            iArr[6] = i5 & 255;
        } else if (i3 == 2) {
            iArr[2] = 5;
        } else if (i3 != 4) {
            if (i3 == 5) {
                iArr[2] = 10;
            } else if (i3 == 8 || i3 == 9) {
                iArr[2] = 8;
                if (u0.b.X1 == 2) {
                    iArr[4] = 0;
                } else {
                    iArr[4] = 128;
                }
                a.f.p().t(LogType.CANBUS, "DataMain.sAudioPlayStatus " + u0.b.X1);
            } else {
                iArr[2] = 11;
            }
        }
        iArr[7] = (y0.f.C0 * 3) & 127;
        if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
            iArr[7] = iArr[7] | 128;
        }
        if (u0.b.f17301a0 == 0) {
            iArr[2] = 0;
        }
        if (u0.b.f17342o == 1) {
            iArr[8] = u0.b.u4;
        } else {
            iArr[8] = 0;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i6 = i2 + 1;
            iArr2[i6] = iArr[i2];
            i2 = i6;
        }
        z.k.s(iArr2);
    }
}
