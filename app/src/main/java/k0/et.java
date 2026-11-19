package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import app.App;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public class et extends nt implements o1.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f4991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f4992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f4993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f4994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f4995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f4996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f4997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f5002m = {2, 3, 4, 5, 1, 6, 7, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5003n = 7;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f5004o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f5005p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5006q = -1;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Time f5007a = new Time();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            this.f5007a = time;
            time.setToNow();
            long millis = this.f5007a.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (et.this.f5005p == millis && et.this.f5006q == zIs24HourFormat) {
                return;
            }
            et.this.f5005p = millis;
            et.this.f5006q = zIs24HourFormat ? 1 : 0;
            Time time2 = this.f5007a;
            z.k.s(227, 36, (byte) time2.hour, (byte) time2.minute, (byte) time2.second);
        }
    }

    public static Process e3() {
        File file = new File("/system/xbin/ru");
        return file.exists() ? Runtime.getRuntime().exec(file.getAbsolutePath()) : Runtime.getRuntime().exec("su");
    }

    public static Process f3(String str) throws Throwable {
        Process processE3 = e3();
        DataOutputStream dataOutputStream = null;
        try {
            DataOutputStream dataOutputStream2 = new DataOutputStream(processE3.getOutputStream());
            try {
                dataOutputStream2.writeBytes(str + "\n");
                dataOutputStream2.writeBytes("exit $?\n");
                try {
                    dataOutputStream2.close();
                } catch (IOException unused) {
                }
                return processE3;
            } catch (Throwable th) {
                th = th;
                dataOutputStream = dataOutputStream2;
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void i3() throws InterruptedException {
        f3("chmod 666 /dev/alarm").waitFor();
    }

    public static void j3(int i2, int i3) {
        try {
            i3();
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, i2);
            calendar.set(12, i3);
            long timeInMillis = calendar.getTimeInMillis();
            if (timeInMillis / 1000 < 2147483647L) {
                SystemClock.setCurrentTimeMillis(timeInMillis);
            }
            if (Calendar.getInstance().getTimeInMillis() - timeInMillis <= 1000) {
            } else {
                throw new IOException("failed to set Date.");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f5004o);
        z.k.s(227, 39, 16);
        z.k.s(227, 39, 23);
        z.k.s(227, 39, 25);
        Time time = new Time(Time.getCurrentTimezone());
        time.setToNow();
        z.k.s(227, 36, (byte) time.hour, (byte) time.minute, (byte) time.second);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        switch (bArr[i2]) {
            case 16:
                byte b2 = bArr[i2 + 2];
                this.f4992c = b2;
                this.f4993d = bArr[i2 + 3];
                this.f4994e = bArr[i2 + 4];
                this.f4995f = bArr[i2 + 5];
                this.f4996g = bArr[i2 + 6];
                this.f4997h = bArr[i2 + 7];
                st.z0(30, b2 & 1);
                st.z0(31, (this.f4992c >> 1) & 1);
                st.z0(32, (this.f4992c >> 2) & 1);
                st.z0(33, (this.f4992c >> 3) & 1);
                st.z0(34, (this.f4992c >> 4) & 1);
                st.z0(35, (this.f4992c >> 5) & 1);
                st.z0(36, (this.f4992c >> 6) & 1);
                st.z0(59, (this.f4992c >> 7) & 1);
                st.z0(7, ((this.f4993d << 8) & 65280) | (this.f4994e & 255));
                st.z0(37, ((this.f4995f << 8) & 65280) | (this.f4996g & 255));
                st.z0(38, this.f4997h & 255);
                break;
            case 17:
                byte b3 = bArr[i2 + 1];
                this.f4991b = b3;
                st.z0(39, b3 & 3);
                break;
            case 18:
                st.z0(8, ((bArr[i2 + 5] & 255) | ((bArr[i2 + 4] << 8) & 65280)) >> (-11999));
                break;
            case 19:
                byte b4 = bArr[i2 + 1];
                this.f4991b = b4;
                st.z0(40, b4 & 1);
                st.z0(41, (this.f4991b >> 1) & 1);
                st.z0(60, (this.f4991b >> 2) & 1);
                break;
            case 20:
                byte b5 = bArr[i2 + 1];
                this.f4991b = b5;
                byte b6 = bArr[i2 + 2];
                this.f4992c = b6;
                this.f4993d = bArr[i2 + 3];
                this.f4994e = bArr[i2 + 4];
                this.f4995f = bArr[i2 + 5];
                this.f4996g = bArr[i2 + 6];
                this.f4997h = bArr[i2 + 7];
                st.z0(42, ((b5 << 8) & 65280) | (b6 & 255));
                st.z0(43, this.f4993d & 1);
                st.z0(44, (this.f4993d >> 1) & 1);
                st.z0(45, (this.f4993d >> 2) & 3);
                st.z0(46, (this.f4993d >> 4) & 3);
                st.z0(61, (this.f4993d >> 6) & 1);
                st.z0(47, ((this.f4994e << 8) & 65280) | (this.f4995f & 255));
                st.z0(48, ((this.f4996g << 8) & 65280) | (this.f4997h & 255));
                break;
            case 21:
                byte b7 = bArr[i2 + 1];
                this.f4991b = b7;
                byte b8 = bArr[i2 + 2];
                this.f4992c = b8;
                byte b9 = bArr[i2 + 3];
                this.f4993d = b9;
                this.f4994e = bArr[i2 + 4];
                this.f4995f = bArr[i2 + 5];
                int i4 = (b7 * 3600) + (b8 * DhcpPacket.DHCP_VENDOR_CLASS_ID) + b9;
                if (!h3()) {
                    j3(this.f4991b, this.f4992c);
                    st.z0(49, i4);
                }
                int i5 = (this.f4994e * 5) + 25;
                int[] iArr = new int[1];
                if (i5 == 25) {
                    i5 = -1;
                }
                iArr[0] = i5;
                st.z0(50, iArr);
                int[] iArr2 = new int[1];
                byte b10 = this.f4995f;
                if (b10 > 10) {
                    b10 = 10;
                }
                iArr2[0] = b10;
                st.z0(51, iArr2);
                break;
            case 22:
                byte b11 = bArr[i2 + 1];
                this.f4991b = b11;
                st.z0(52, b11 & 1);
                st.z0(53, (this.f4991b >> 1) & 1);
                st.z0(54, (this.f4991b >> 2) & 1);
                break;
            case 23:
                byte b12 = bArr[i2 + 1];
                this.f4991b = b12;
                this.f4992c = bArr[i2 + 2];
                this.f4993d = bArr[i2 + 3];
                this.f4994e = bArr[i2 + 4];
                this.f4995f = bArr[i2 + 5];
                st.z0(11, b12 & 7);
                st.z0(20, (this.f4991b >> 3) & 1);
                st.z0(12, (this.f4991b >> 7) & 1);
                st.z0(13, (this.f4992c >> 1) & 1);
                int i6 = (this.f4992c >> 2) & 7;
                this.f4998i = i6;
                if (i6 < 0) {
                    this.f4998i = 0;
                } else if (i6 > 7) {
                    this.f4998i = 7;
                }
                st.z0(18, this.f4998i);
                this.f4999j = 0;
                this.f5000k = 0;
                this.f5001l = 0;
                byte b13 = this.f4992c;
                int i7 = (b13 >> 5) & 7;
                if (i7 == 0) {
                    this.f5000k = 1;
                } else if (i7 == 1) {
                    this.f5000k = 1;
                    this.f5001l = 1;
                } else if (i7 == 2) {
                    this.f5001l = 1;
                } else if (i7 == 3) {
                    this.f4999j = 1;
                    this.f5001l = 1;
                }
                st.z0(17, (b13 >> 5) & 7);
                st.z0(14, this.f4999j);
                st.z0(15, this.f5000k);
                st.z0(16, this.f5001l);
                st.z0(19, this.f4993d + 36);
                st.z0(21, this.f4994e);
                st.z0(22, this.f4995f & 1);
                break;
            case 24:
                byte b14 = bArr[i2 + 1];
                this.f4991b = b14;
                this.f4992c = bArr[i2 + 2];
                this.f4993d = bArr[i2 + 3];
                if (pt.W == 0) {
                    st.z0(1, (b14 >> 7) & 1);
                    st.z0(2, this.f4992c & 1);
                } else {
                    st.z0(2, (b14 >> 7) & 1);
                    st.z0(1, this.f4992c & 1);
                }
                st.z0(4, (this.f4992c >> 1) & 1);
                st.z0(3, (this.f4992c >> 2) & 1);
                st.z0(5, (this.f4992c >> 3) & 1);
                st.z0(0, (this.f4992c >> 6) & 1);
                st.z0(55, (this.f4992c >> 7) & 1);
                st.z0(56, this.f4993d & 1);
                break;
            case 25:
                byte b15 = bArr[i2 + 1];
                this.f4991b = b15;
                this.f4992c = bArr[i2 + 2];
                int i8 = b15 & DhcpPacket.DHCP_DOMAIN_NAME;
                this.f5003n = i8;
                if (i8 > 7) {
                    this.f5003n = 7;
                }
                st.z0(57, this.f5002m[this.f5003n]);
                st.z0(58, this.f4992c & 1);
                break;
            case 26:
                byte b16 = bArr[i2 + 1];
                this.f4991b = b16;
                this.f4992c = bArr[i2 + 2];
                this.f4993d = bArr[i2 + 3];
                this.f4994e = bArr[i2 + 4];
                this.f4995f = bArr[i2 + 5];
                this.f4996g = bArr[i2 + 6];
                st.z0(64, (b16 >> 4) & 7);
                st.z0(62, this.f4991b & 3);
                st.z0(63, (this.f4991b >> 2) & 3);
                st.z0(65, this.f4992c & 1);
                st.z0(66, (this.f4992c >> 1) & 1);
                st.z0(67, (this.f4992c >> 2) & 1);
                st.z0(68, (this.f4992c >> 3) & 7);
                st.z0(69, this.f4993d & 7);
                st.z0(70, (this.f4993d >> 3) & 7);
                st.z0(71, (this.f4993d >> 6) & 3);
                st.z0(72, this.f4994e & 1);
                st.z0(73, (this.f4994e >> 1) & 1);
                st.z0(74, (this.f4994e >> 2) & 1);
                st.z0(75, (this.f4994e >> 3) & 1);
                st.z0(76, (this.f4994e >> 4) & 3);
                st.z0(77, this.f4995f & 255);
                st.z0(78, this.f4996g & 1);
                st.z0(79, (this.f4996g >> 1) & 1);
                st.z0(80, (this.f4996g >> 2) & 1);
                st.z0(81, (this.f4996g >> 3) & 1);
                st.z0(82, (this.f4996g >> 4) & 1);
                st.z0(83, (this.f4996g >> 5) & 1);
                st.z0(84, (this.f4996g >> 6) & 3);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f5004o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 100) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 1:
                if (g3(iArr, 1)) {
                    if (iArr[0] > 7) {
                        iArr[0] = 6;
                    } else if (iArr[0] <= 0) {
                        iArr[0] = 1;
                    }
                    int i3 = 0;
                    while (true) {
                        int[] iArr2 = this.f5002m;
                        if (i3 >= iArr2.length) {
                            z.k.s(227, 32, this.f5003n);
                        } else {
                            if (iArr[0] == iArr2[i3]) {
                                this.f5003n = i3;
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 2:
                if (g3(iArr, 1)) {
                    int[] iArr3 = new int[3];
                    iArr3[0] = 227;
                    iArr3[1] = 35;
                    iArr3[2] = iArr[0] <= 0 ? 0 : 1;
                    z.k.s(iArr3);
                }
                break;
            case 3:
                if (g3(iArr, 1)) {
                    z.k.s(227, 37, iArr[0]);
                }
                break;
            case 4:
                if (g3(iArr, 1)) {
                    z.k.s(227, 38, iArr[0]);
                }
                break;
            case 5:
                if (g3(iArr, 1)) {
                    z.k.s(227, 39, iArr[0]);
                }
                break;
            case 6:
                if (g3(iArr, 1)) {
                    o1.b0.i("长程续航：" + iArr[0]);
                    z.k.s(227, 40, iArr[0]);
                }
                break;
            case 7:
                if (g3(iArr, 3)) {
                    z.k.s(227, 36, iArr[0], iArr[1], iArr[2]);
                }
                break;
            case 8:
                if (g3(iArr, 2)) {
                    z.k.s(227, 41, iArr[0], iArr[1]);
                }
                break;
        }
    }

    public final boolean g3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }

    public boolean h3() {
        return Settings.System.getInt(App.c().getContentResolver(), "gps_auto_time", 1) == 1;
    }

    @Override // o1.r
    public void z1(byte[] bArr, int i2, int i3) {
        U2(bArr, i2, i3);
    }
}
