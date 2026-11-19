package b;

import android.util.Log;
import com.syu.jni.JniSerial;
import g.e;
import g.f;
import java.util.HashMap;
import o1.m;
import o1.s0;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashMap<String, Integer> f260d = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f263c = -1;

    public interface a {
        void b(byte[] bArr);
    }

    public static class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f269f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f270g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Runnable f271h;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f272a = -1;

            /* JADX INFO: renamed from: b.c$b$a$a, reason: collision with other inner class name */
            public class RunnableC0010a implements Runnable {
                public RunnableC0010a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    b.this.d(false);
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i2 = u0.b.f17315f;
                if (i2 != this.f272a) {
                    this.f272a = i2;
                    if (i2 == 0) {
                        b.this.d(true);
                    } else if (i2 > 0) {
                        int iE = e.e();
                        m.a().postDelayed(new RunnableC0010a(), (e.p() == 48 || iE == 44 || iE == 60 || iE == 46 || iE == 47) ? 7000 : 4000);
                    }
                }
            }
        }

        public b(c cVar) {
            this(cVar, null);
        }

        public boolean a() {
            return this.f268e;
        }

        public void c(boolean z2) {
            if (this.f269f != z2) {
                this.f269f = z2;
                if (z2) {
                    u0.c.f17371c.a(this.f271h, 1);
                } else {
                    u0.c.f17371c.d(this.f271h);
                }
            }
        }

        public void d(boolean z2) {
            if (this.f268e != z2) {
                this.f268e = z2;
                if (z2 || !this.f270g) {
                    return;
                }
                synchronized (this) {
                    notify();
                    this.f270g = false;
                }
            }
        }

        public synchronized void e(a aVar) {
            if (aVar != null) {
                if (!aVar.equals(this.f266c)) {
                    this.f266c = aVar;
                    start();
                    if (this.f270g) {
                        synchronized (this) {
                            notify();
                            this.f270g = false;
                        }
                    }
                }
            }
        }

        public void f(int... iArr) {
            c cVar;
            if (this.f268e || (cVar = this.f265b) == null) {
                return;
            }
            cVar.f(iArr);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f267d) {
                c cVar = this.f265b;
                a aVar = this.f266c;
                if (this.f269f && cVar != null) {
                    if (this.f268e) {
                        cVar.a();
                    } else {
                        cVar.b();
                    }
                }
                if (cVar == null || aVar == null || this.f268e) {
                    synchronized (this) {
                        try {
                            this.f270g = true;
                            wait();
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                            this.f270g = false;
                        }
                    }
                } else {
                    aVar.b(cVar.c());
                }
            }
        }

        public b(c cVar, a aVar) {
            this.f264a = false;
            this.f267d = true;
            this.f268e = false;
            this.f269f = false;
            this.f270g = false;
            this.f271h = new a();
            this.f265b = cVar;
            this.f266c = aVar;
            if (cVar == null) {
                return;
            }
            cVar.b();
            e(aVar);
        }
    }

    public c(String str, int i2) {
        this.f261a = str;
        this.f262b = i2;
    }

    public synchronized void a() {
        if (this.f263c >= 0) {
            if (f.n(12) || f.n(11)) {
                JniSerial.setup(this.f263c, 2400, 8, 78, 1);
            }
            JniSerial.close(this.f263c);
            this.f263c = -1;
            f260d.put(this.f261a, -1);
        }
    }

    public int b() {
        Integer numValueOf = f260d.get(this.f261a);
        if (numValueOf == null || numValueOf.intValue() < 0) {
            numValueOf = Integer.valueOf(JniSerial.open(this.f261a));
            if (numValueOf.intValue() >= 0) {
                e(this.f262b, numValueOf.intValue());
                f260d.put(this.f261a, numValueOf);
            }
        }
        this.f263c = numValueOf.intValue();
        return numValueOf.intValue();
    }

    public byte[] c() {
        int i2 = this.f263c;
        if (i2 >= 0) {
            return JniSerial.read(i2, 512, 2);
        }
        return null;
    }

    public int d(int i2) {
        return e(i2, this.f263c);
    }

    public synchronized int e(int i2, int i3) {
        if (i3 < 0) {
            return -1;
        }
        this.f262b = i2;
        int upVar = JniSerial.setup(i3, i2, 8, 78, 1);
        Log.e("ec", "------------  mfd : " + i3 + " path : " + this.f261a + " baud :" + i2 + " ret:" + upVar);
        return upVar;
    }

    public synchronized int f(int... iArr) {
        int i2;
        int i3;
        i2 = -1;
        if ((iArr == null ? 0 : iArr.length) > 0 && (i3 = this.f263c) >= 0) {
            JniSerial.write(i3, s0.r(iArr), 0, iArr.length);
            i2 = 0;
        }
        return i2;
    }
}
