package k0;

import android.drm.DrmManagerClient;
import android.text.format.Time;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class lf extends nt implements o1.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7554b = new byte[1024];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7555c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7556d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7557e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f7558f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f7559g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f7560h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f7561i = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            lf.c3(new byte[]{83, 87, -128, 7, 6, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, (byte) time.second});
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(lf.this.f7561i);
            lf.this.f7559g = (byte) 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lf lfVar = lf.this;
            byte b2 = (byte) (lfVar.f7559g - 1);
            lfVar.f7559g = b2;
            if (b2 > 0) {
                z.k.s(227, 128, 1, 85);
            } else {
                l0.b0.p0(lfVar.f7561i);
                lf.this.f7559g = (byte) 5;
            }
        }
    }

    public static void c3(byte[] bArr) {
        if (bArr == null || bArr.length <= 2) {
            return;
        }
        byte b2 = 0;
        for (byte b3 : bArr) {
            for (int i2 = 0; i2 < 8; i2++) {
                byte b4 = (byte) (b2 << 1);
                b2 = (byte) (b4 ^ ((((b3 << i2) ^ b4) & 128) != 0 ? (byte) 9 : (byte) 0));
            }
        }
        byte[] bArr2 = new byte[bArr.length + 1];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr2[i3] = bArr[i3];
        }
        bArr2[bArr.length] = (byte) (b2 & 127);
        z.k.q(bArr2);
        a.f.p().t(LogType.CANBUS, "OBD Write--> " + o1.b0.d(bArr, 0, bArr.length));
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        switch (iArr[0]) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1) {
                        a3(14);
                    }
                } else if (pt.f9203g[10] == 0) {
                    a3(14);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        a3(12);
                    }
                } else if (pt.f9203g[11] == 0) {
                    a3(12);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (pt.f9203g[77] == 5) {
                        a3(11);
                    }
                } else if (pt.f9203g[77] != 5) {
                    a3(11);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (pt.f9203g[38] == 1) {
                        a3(13);
                    }
                } else if (pt.f9203g[38] == 0) {
                    a3(13);
                }
                break;
            case 38:
                if (iArr[1] == 0) {
                    if (pt.f9203g[12] == 1) {
                        a3(6);
                    }
                } else if (pt.f9203g[12] == 0) {
                    a3(5);
                }
                break;
            case 39:
                int i2 = iArr[1];
                if (i2 == -2) {
                    a3(4);
                    break;
                } else if (i2 == -1) {
                    a3(3);
                    break;
                }
                break;
            case 41:
                if (iArr[1] == 0) {
                    a3(2);
                } else {
                    a3(1);
                }
                break;
            case 42:
                if (iArr[1] == 0) {
                    a3(2);
                } else {
                    a3(1);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 1;
        u0.c.f17381m.a(this.f7560h, 1);
        st.A(this.f7558f);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 != 33) {
            if (b2 != 48) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        int i4 = bArr[i2 + 2] & 255;
        int i5 = bArr[i2 + 3] & 255;
        int i6 = bArr[i2 + 4] & 255;
        int i7 = bArr[i2 + 5] & 255;
        int i8 = i4 & 255;
        if (i8 == 0) {
            st.z0(27, -1);
        } else if (i8 == 1) {
            st.z0(27, -2);
        } else if (i8 != 17) {
            st.z0(27, i8);
        } else {
            st.z0(27, -3);
        }
        st.z0(21, i5 & 15);
        st.z0(77, i6 & 255);
        st.z0(38, (i7 >> 7) & 1);
        st.z0(12, (i7 >> 6) & 1);
        st.z0(11, (i7 >> 5) & 1);
        st.z0(10, (i7 >> 0) & 1);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f7560h);
        l0.b0.p0(this.f7561i);
        st.r0(this.f7558f);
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
        if (i2 == 0) {
            z.k.s(227, 130, 2, iArr[0], 1);
            return;
        }
        if (i2 == 1029 && T2(iArr, 2) && iArr[2] >= 0 && iArr[2] <= 650) {
            int iW = (iArr[1] * 4096) / a.f.w();
            int i3 = (iArr[2] * 4096) / 650;
            if (iArr[0] == 1) {
                iArr[0] = 17;
            } else {
                iArr[0] = 16;
            }
            c3(new byte[]{83, 87, -128, 6, 7, (byte) iArr[0], (byte) ((iW >> 8) & 255), (byte) (iW & 255), (byte) ((i3 >> 8) & 255), (byte) (i3 & 255)});
        }
    }

    public final void a3(int i2) {
        z.k.s(227, 130, 2, i2, 1);
    }

    @Override // o1.q
    public void b(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        if (bArr != null) {
            a.f.p().t(LogType.CANBUS, "OBD Rcv--> " + o1.b0.d(bArr, 0, bArr.length));
            int[] iArr = new int[bArr.length];
            int length = bArr.length + (-1);
            for (int i5 = 0; i5 < length; i5++) {
                iArr[i5] = bArr[i5] & 255;
            }
            o1.x.B(pt.f9201f, 1052, iArr);
        }
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.f7555c + bArr.length > 1024) {
            this.f7555c = 0;
            this.f7556d = 0;
            this.f7557e = 0;
        }
        System.arraycopy(bArr, 0, this.f7554b, this.f7555c, bArr.length);
        int length2 = this.f7555c + bArr.length;
        this.f7555c = length2;
        int i6 = this.f7557e;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f7554b[2];
            int i7 = 3;
            while (true) {
                i4 = this.f7557e;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f7554b[i7]);
                i7++;
            }
            byte b3 = (byte) ((b2 - 1) & 255);
            byte[] bArr2 = this.f7554b;
            if (b3 == bArr2[i4]) {
                pt.f9197d.U2(bArr2, 2, bArr2[2] + 2);
                this.f7556d = this.f7557e + 1;
            } else {
                this.f7556d = 2;
            }
            this.f7557e = 0;
        }
        int i8 = this.f7555c - 3;
        while (true) {
            i2 = this.f7556d;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f7554b;
            if (bArr3[i2] == 83 && bArr3[i2 + 1] == 87) {
                if (this.f7557e > 512) {
                    this.f7557e = 0;
                } else {
                    int i9 = bArr3[i2 + 2] + i2 + 4;
                    this.f7557e = i9;
                    if (i9 >= this.f7555c) {
                        this.f7557e = i9 - i2;
                        break;
                    }
                    byte b4 = bArr3[i2 + 2];
                    int i10 = i2 + 3;
                    while (true) {
                        i3 = this.f7557e;
                        if (i10 >= i3) {
                            break;
                        }
                        b4 = (byte) (b4 + this.f7554b[i10]);
                        i10++;
                    }
                    byte b5 = (byte) ((b4 - 1) & 255);
                    byte[] bArr4 = this.f7554b;
                    if (b5 == bArr4[i3]) {
                        nt ntVar = pt.f9197d;
                        int i11 = this.f7556d;
                        ntVar.U2(bArr4, i11 + 2, bArr4[i11 + 2] + 2);
                        this.f7556d = this.f7557e;
                    } else {
                        this.f7556d++;
                    }
                    this.f7557e = 0;
                }
            }
            this.f7556d++;
        }
        if (i2 != 0) {
            int i12 = this.f7555c - i2;
            this.f7555c = i12;
            if (i12 != 0) {
                byte[] bArr5 = this.f7554b;
                System.arraycopy(bArr5, i2, bArr5, 0, i12);
            }
            this.f7556d = 0;
        }
    }
}
