
function Element(element) {

    this.getPositionRelative = function () {
        return new Position(jQuery(element).position().top, jQuery(element).position().left);
    };

    this.getPositionAbsolute = function () {
        return new Position(jQuery(element).offset().left);
    };

    this.getSize = function () {
        return new Size(jQuery(element).width(), jQuery(element).height());
    };

}

function Position(left, top) {

    this.top = top;
    this.left = left;

}

function Size(width, height) {

    this.width = width;
    this.height = height;
}

function trim(str, chars) {
    return ltrim(rtrim(str, chars), chars);
}

function ltrim(str, chars) {
    chars = chars || "\\s";
    return str.replace(new RegExp("^[" + chars + "]+", "g"), "");
}

function rtrim(str, chars) {
    chars = chars || "\\s";
    return str.replace(new RegExp("[" + chars + "]+$", "g"), "");
}