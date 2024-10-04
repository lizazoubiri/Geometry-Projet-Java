package fr.univamu.geometry;

public sealed interface Polygone extends Shape permits Regular, Star
     int nbVertices();

     public Vector2D getVertex(int i);

     public default SvgElement toSvg(){

}
