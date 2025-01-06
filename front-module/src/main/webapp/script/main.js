function init() {
    meuMapa = new ol.Map({
        target: 'MeuMapa',
        renderer: 'canvas',
        view: new ol.View({
            projection: 'EPSG:900913',
            center: [0, 0],
            zoom: 2
        })
    });
    var openStreetMapLayer = new ol.layer.Tile({
        source: new ol.source.OSM()
    });
    meuMapa.addLayer(openStreetMapLayer);
    return meuMapa;
}

function addPonto(meuMapa, lat, long, idUsu) {
    var iconFeature = new ol.Feature({
        geometry: new ol.geom.Point([long, lat]),
        name: 'place',
        id: idUsu
    });
    var iconStyle = new ol.style.Style({
        image: new ol.style.Icon(({
            anchor: [0.5, 46],
            anchorXUnits: 'fraction',
            anchorYUnits: 'pixels',
            opacity: 0.75,
            src: 'media/placeholder.png'
        }))
    });
    iconFeature.setStyle(iconStyle);
    var vectorSource = new ol.source.Vector({
        features: [iconFeature]
    });
    var vectorLayer = new ol.layer.Vector({
        source: vectorSource
    });
    meuMapa.addLayer(vectorLayer);
}

function finalize(meuMapa) {
    var element = document.getElementById('popup');
    var popup = new ol.Overlay({
        element: element,
        positioning: 'bottom-center',
        stopEvent: false
    });
    meuMapa.addOverlay(popup);
    meuMapa.on('click', function (evt) {
        var feature = meuMapa.forEachFeatureAtPixel(evt.pixel,
                function (feature, layer) {
                    return feature;
                });
        if (feature) {
            popup.setPosition(evt.coordinate);
            var idUsu = feature.get('id');
            var urlString = 'http://localhost:8080/WebRest/services/usumarvel/';
            urlString = urlString.concat(idUsu);
            $.ajax({
                url: urlString,
                data: {
                    format: 'json'
                },
                success: function (data) {
                    $(element).popover({
                        'placement': 'top',
                        'html': true,
                        'content': "<p><strong>" + data.nome + " " + data.sobrenome + " - " + data.characterName + "</strong></p>\
                            <img class='img-thumbnail img-responsive pull-left' src='" + data.characterImg + "'>\
                            <p><strong>Descrição:</strong><small> " + data.characterDesc + "</small></p>"
                    });
                    $(element).popover('show');
                },
                error: function (e) {
                    console.log(e.message);
                },
                type: 'GET'
            });
        } else {
            $(element).popover('destroy');
        }
    });
    var target = meuMapa.getTarget();
    var jTarget = typeof target === "string" ? $("#" + target) : $(target);
    $(meuMapa.getViewport()).on('mousemove', function (e) {
        var pixel = meuMapa.getEventPixel(e.originalEvent);
        var hit = meuMapa.forEachFeatureAtPixel(pixel, function (feature, layer) {
            return true;
        });
        if (hit) {
            jTarget.css("cursor", "pointer");
        } else {
            jTarget.css("cursor", "");
        }
    });
}