#version 430

// lokális változók: két tömb 
vec4 positions[6] = vec4[6](
	vec4(-1, -1, 0, 1),
	vec4( 1, -1, 0, 1),
	vec4(-1,  1, 0, 1),

	vec4(-1,  1, 0, 1),
	vec4( 1, -1, 0, 1),
	vec4( 1,  1, 0, 1)
);

vec4 colors[6] = vec4[6](
	vec4(1, 0, 0, 1),
	vec4(0, 1, 0, 1),
	vec4(0, 0, 1, 1),

	vec4(0, 0, 1, 1),
	vec4(0, 1, 0, 1),
	vec4(1, 1, 1, 1)
);

uniform float ElapsedTimeInSec = 0.0;

uniform vec2 translateVec = vec2(0, 0);
uniform float rotate = 0;

// a pipeline-ban tovább adandó értékek 
out vec2 position;
out vec4 color;

void main()
{
	mat4 identity = mat4(
		1, 0, 0, 0,
		0, 1, 0, 0,
		0, 0, 1, 0,
		0, 0, 0, 1
	);

	mat4 translate = mat4(
		1, 0, 0, translateVec.x,
		0, 1, 0, translateVec.y,
		0, 0, 1, 0,
		0, 0, 0, 1
	);
	
//	float a = ElapsedTimeInSec; // 3.141592653 / 4.0;
	float a = rotate;
	mat4 rotateZ = mat4(
		cos(a), -sin(a), 0, 0,
		sin(a), cos(a), 0, 0,
		0, 0, 1, 0,
		0, 0, 0, 1
	);

	mat4 rotateY = mat4(
		cos(a), 0, sin(a), 0,
		0, 1, 0, 0,
		-sin(a), 0, cos(a), 0,
		0, 0, 0, 1
	);

	mat4 scale = mat4(
		0.16, 0, 0, 0,
		0, 0.09, 0, 0,
		0, 0, 1, 0,
		0, 0, 0, 1
	);

	// gl_VertexID: https://www.khronos.org/registry/OpenGL-Refpages/gl4/html/gl_VertexID.xhtml
	gl_Position = transpose(translate) * transpose(rotateZ) * transpose(scale) * positions[gl_VertexID];
	position = positions[gl_VertexID].xy;
//	position = (transpose(scale) * positions[gl_VertexID]).xy;
	color = colors[gl_VertexID];
}
