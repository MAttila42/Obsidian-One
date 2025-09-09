#version 430

// pipeline-ból bejövő per-fragment attribútumok 
in vec2 position;
in vec4 color;

// kimenő érték - a fragment színe 
out vec4 outputColor;

// !!!!! VARÁZSLAT !!!!
// Erről bővebben később...
uniform float ElapsedTimeInSec = 0.0;
uniform float width = 1.0;
// !!!!!!!!!!!!

uniform float r = 0.5;
uniform float w = 0.01;
uniform vec2 c = vec2(0, 0);

float myFunc(const float t)
{
	return pow(abs(sin(t * 2 * 3.14 + ElapsedTimeInSec)), width);
}

void main()
{
//	float len = length(position - c);
//	if (len + w >= r && len - w <= r)
//		outputColor = color * 1.2;
//	else discard;

	outputColor = vec4(vec3(myFunc(position.x)), 1);
//	outputColor = color;
}
