#include "CameraManipulator.h"

#include "Camera.h"

#include <SDL2/SDL.h>

CameraManipulator::CameraManipulator()
{
}

CameraManipulator::~CameraManipulator()
{
}

void CameraManipulator::SetCamera( Camera* _pCamera )
{
    m_pCamera = _pCamera;

    if ( !m_pCamera ) return;

	m_center = _pCamera->GetAt();
	glm::vec3 toCenter = m_center - _pCamera->GetEye();

	m_distance = glm::length(toCenter);

	m_u = atan2f(toCenter.z, toCenter.x);
	m_v = acosf(toCenter.y / m_distance);

	m_worldUp = _pCamera->GetWorldUp();
}

void CameraManipulator::Update( float _deltaTime )
{
    if ( !m_pCamera ) return;

	glm::vec3 lookDirection(
		cosf(m_u) * sinf(m_v),
		cosf(m_v),
		sinf(m_u) * sinf(m_v)
	);

	glm::vec3 eye = m_center - m_distance * lookDirection;

	glm::vec3 right = glm::normalize(glm::cross(lookDirection, m_worldUp));
	glm::vec3 forward = glm::normalize(glm::cross(m_worldUp, right));
	glm::vec3 deltaPosition = m_goForward * forward * 10.f * _deltaTime +
		m_goRight * right * 10.f * _deltaTime;

	eye += deltaPosition;
	m_center += deltaPosition;

	m_pCamera->SetView(eye, m_center, m_worldUp);
}


void CameraManipulator::KeyboardDown(const SDL_KeyboardEvent& key)
{
	switch ( key.keysym.sym )
	{
	case SDLK_LSHIFT:
	case SDLK_RSHIFT:
		break;
	case SDLK_w:
		m_goForward = 1.f;
		break;
	case SDLK_s:
		m_goForward = -1.f;	
		break;
	case SDLK_a:
		m_goRight = -1.f;
		break;
	case SDLK_d:
		m_goRight = 1.f;
		break;
	case SDLK_e:
		break;
	case SDLK_q:
		break;
	}
}

void CameraManipulator::KeyboardUp(const SDL_KeyboardEvent& key)
{
	
	switch ( key.keysym.sym )
	{
	case SDLK_LSHIFT:
	case SDLK_RSHIFT:
		break;
	case SDLK_w:
	case SDLK_s:
		m_goForward = 0.f;
		break;
	case SDLK_a:
	case SDLK_d:
		m_goRight = 0.f;
		break;
	case SDLK_q:
	case SDLK_e:
		break;
	}
}


void CameraManipulator::MouseMove(const SDL_MouseMotionEvent& mouse)
{
	if ( mouse.state & SDL_BUTTON_LMASK )
	{
		float du = mouse.xrel / 100.f;
		float dv = mouse.yrel / 100.f;

		m_u += du;
		m_v = glm::clamp(m_v + dv, 0.1f, 3.1f);
	}
	if ( mouse.state & SDL_BUTTON_RMASK )
	{
	}
}

void CameraManipulator::MouseWheel(const SDL_MouseWheelEvent& wheel)
{
}
