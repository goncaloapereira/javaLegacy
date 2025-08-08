<script type="text/javascript">

    var settings = {"piwik": {
            "url": "https://analytics.mj.pt/",
            "id": 77
        }
    };

    var _paq = _paq || [];
    _paq.push(['trackPageView']);
    _paq.push(['enableLinkTracking']);
    (function () {
        var u = settings.piwik.url;
        _paq.push(['setTrackerUrl', u + "index.php"]);
        _paq.push(['setSiteId', settings.piwik.id]);
        var d = document, g = d.createElement('script'), s = d.getElementsByTagName('script')[0];
        g.type = 'text/javascript';
        g.async = true;
        g.defer = true;
        g.src = u + 'analytics.js';
        s.parentNode.insertBefore(g, s);
    })();
</script>
<noscript><p><img src="https://analytics.mj.pt/index.php?idsite=77" style="border:0;" alt="" /></p></noscript>