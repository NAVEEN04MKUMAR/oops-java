package com.naveen.oop.polymorphism;

/**
 * <b>Method overriding.</b>
 *
 * <p>A subclass provides its own implementation of a method that already exists in the
 * parent, with the same name, parameters and (compatible) return type. {@code @Override}
 * asks the compiler to verify that a parent method is really being overridden.
 */
public class MethodOverriding {

    static class WebBrowser {
        void renderPage() {
            System.out.println("generic web browser");
        }
    }

    static class Mosaic extends WebBrowser {
        @Override
        void renderPage() {
            System.out.println("Mosaic");
        }
    }

    static class Netscape extends WebBrowser {
        @Override
        void renderPage() {
            System.out.println("Netscape");
        }
    }

    static class InternetExplorer extends WebBrowser {
        @Override
        void renderPage() {
            System.out.println("Internet Explorer");
        }
    }

    static class Firefox extends WebBrowser {
        @Override
        void renderPage() {
            System.out.println("Firefox");
        }
    }

    static class Chrome extends WebBrowser {
        @Override
        void renderPage() {
            System.out.println("Chrome");
        }
    }

    static class Safari extends WebBrowser {
        @Override
        void renderPage() {
            System.out.println("Safari");
        }
    }

    public static void main(String[] args) {
        WebBrowser[] browsers = {
            new WebBrowser(), new Mosaic(), new Netscape(), new InternetExplorer(),
            new Firefox(), new Chrome(), new Safari()
        };
        for (WebBrowser b : browsers) {
            b.renderPage(); // each object runs its own overridden version
        }
    }
}
