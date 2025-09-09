#version 430

// pipeline-ból bejövő per-fragment attribútumok
in vec2 textureCoords;

// kimenő érték - a fragment színe
out vec4 outputColor;

// textúra mintavételező objektum
uniform sampler2D textureImage;
uniform sampler2D textureMaskImage;

void main()
{
	float mask = texture(textureMaskImage, textureCoords).x;
	if (mask < 0.1)
	{
		discard;
		return;
	}

	outputColor = texture( textureImage, textureCoords );
}
