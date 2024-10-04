package fr.univamu.geometry;

import fr.univamu.svg.SvgElement;

import static fr.univamu.svg.SvgAttribute.tag;

public record Disc(double radius, Vector2D centre)implements Shape {
@Override
    public SvgElement toSvg() {
        return new SvgElement( "circle")
                .add(tag("r", radius))
                .add(tag("cx", centre))
                .add(tag("cy", centre.y()));
    }
}




