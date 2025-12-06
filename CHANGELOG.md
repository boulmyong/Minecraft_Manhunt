# Changelog

모든 주목할만한 변경 사항이 이 파일에 기록됩니다.

## [1.1.0] - 2025-12-07

### 추가됨
- **TAB 자동완성 시스템** (`ManhuntTabCompleter.java`)
  - 명령어 입력 시 자동으로 사용 가능한 명령어 제안
  - 권한별 명령어 필터링
  - 플레이어 이름 자동 완성

- **5-계층 권한 시스템**
  - `manhunt.admin`: 관리자 권한
    - `manhunt.admin.menu`: 관리자 메뉴 접근
    - `manhunt.admin.control`: 게임 제어
    - `manhunt.admin.manage`: 플레이어 관리
  - `manhunt.play`: 게임 플레이 권한
    - `manhunt.play.join`: 게임 참여
    - `manhunt.play.leave`: 게임 나가기
    - `manhunt.play.menu`: 플레이어 메뉴
  - `manhunt.config`: 설정 관리 권한
    - `manhunt.config.get`: 설정 조회
    - `manhunt.config.set`: 설정 변경
    - `manhunt.config.reload`: 설정 재로드

- **관리자 GUI 메뉴 시스템**
  - `AdminMenuManager.java`: 메뉴 라이프사이클 관리 (싱글톤 패턴)
  - `AdminMenu.java`: 관리자 메인 메뉴 (54-슬롯)
    - 플레이어 관리, 게임 설정, 게임 현황, 게임 제어, 통계/로그
  - `PlayerManagementMenu.java`: 플레이어 관리 메뉴 (27-슬롯)
    - 페이지 기반 네비게이션 (8 플레이어/페이지)
  - `GameSettingsMenu.java`: 게임 설정 메뉴 (27-슬롯)
    - 게임 시간, 헌터 목숨, 러너 목숨, 월드보더, 사망자 채팅 설정
  - `GameStatusMenu.java`: 게임 현황 메뉴 (27-슬롯)
    - 게임 상태, 경과/남은 시간, 팀별 플레이어 목록
  - `GameControlMenu.java`: 게임 제어 메뉴 (27-슬롯)
    - 게임 시작, 중지, 일시중지, 재개, 리셋 버튼
  - `AdminInventoryClickListener.java`: 모든 관리자 메뉴 클릭 이벤트 처리

- **확장된 명령어**
  - `/manhunt admin.menu`: 관리자 메뉴 열기
  - `/manhunt admin.team <플레이어> <역할>`: 플레이어 팀 강제 변경
  - `/manhunt admin.kick <플레이어>`: 플레이어를 게임에서 제거

- **확장된 권한 검증 메서드** (`PermissionUtil.java`)
  - `canAccessAdminMenu(Player)`: 관리자 메뉴 접근 권한 확인
  - `canControlGame(Player)`: 게임 제어 권한 확인
  - `canManageTeam(Player)`: 플레이어 관리 권한 확인
  - `canChangeOwnRole(Player)`: 역할 변경 권한 확인
  - `canJoinLeaveGame(Player)`: 게임 참여/나가기 권한 확인
  - `canGetConfig(Player)`, `canSetConfig(Player)`, `canReloadConfig(Player)`: 설정 관리 권한 확인

### 변경됨
- `ManhuntCommand.java`: 3개의 새로운 관리자 명령어 핸들러 추가
- `ManhuntPlugin.java`: 
  - `AdminMenuManager` 초기화
  - `AdminInventoryClickListener` 등록
  - `ManhuntTabCompleter` 등록

### 개선사항
- OP가 아닌 플레이어도 세부 권한을 통해 관리 기능 접근 가능
- 직관적인 GUI 기반 게임 관리 도구
- 더 나은 사용자 경험을 위한 권한 세분화

### 기술 통계
- **추가된 코드 라인**: ~1,000줄
- **신규 클래스**: 7개 (ManhuntTabCompleter, AdminMenuManager, AdminMenu, PlayerManagementMenu, GameSettingsMenu, GameStatusMenu, GameControlMenu, AdminInventoryClickListener)
- **확장된 클래스**: 3개 (PermissionUtil, ManhuntCommand, ManhuntPlugin)
- **JAR 파일 크기**: 67.7 KB (v1.0 대비 49% 증가)
- **총 코드 라인**: 3,604줄

---

## [1.0.0] - 2025-12-07

### 추가됨
- **게임 시스템**
  - 러너(Runner), 헌터(Hunter), 관전자(Spectator), 사망자(Deceased) 4가지 역할
  - 대기(WAITING), 진행중(RUNNING), 일시정지(PAUSED), 종료(ENDED) 게임 상태
  - 자동 타이머 (기본 30분)
  - 목숨 시스템 (헌터 3목숨, 러너 1목숨)

- **플레이어 관리**
  - 게임 중 역할 변경 및 전환
  - 플레이어 사망 시 자동으로 사망자 팀으로 전환
  - 팀별 채팅 필터링

- **게임 규칙**
  - 같은 팀 간 피해 불가
  - 사망자 팀은 블록 파괴 불가
  - 러너는 게임 시작 후 5분간 무적 상태
  - 시간 초과 시 러너 팀 자동 승리

- **GUI 시스템**
  - 인벤토리 기반 역할 선택 메뉴
  - 색상 코드 지원 (빨강=러너, 파랑=헌터, 회색=관전자)

- **명령어**
  - `/manhunt help`: 도움말
  - `/manhunt join`: 게임 참가
  - `/manhunt leave`: 게임 탈퇴
  - `/manhunt role <역할>`: 역할 변경
  - `/manhunt list`: 참가 플레이어 목록
  - `/manhunt status`: 게임 상태
  - `/manhunt start`: 게임 시작
  - `/manhunt stop`: 게임 종료
  - `/manhunt pause`: 게임 일시정지
  - `/manhunt resume`: 게임 재개
  - `/manhunt reset`: 게임 초기화
  - `/manhunt config`: 설정 관리
  - `/manhunt menu`: 역할 선택 메뉴

- **설정 시스템**
  - YAML 기반 게임 설정
  - 월드보더 지원
  - 게임 시간, 목숨 수 커스터마이징

- **이벤트 시스템**
  - 플레이어 이벤트 처리 (참가/탈퇴/사망)
  - 피해 처리 및 제어
  - 블록 파괴 제한
  - 채팅 필터링

### 기술 통계
- **클래스 개수**: 25개
- **총 코드 라인**: 약 2,600줄
- **JAR 파일 크기**: 45.5 KB
- **권한 노드**: 2개 (기본 시스템)

---

## 버전 관리 정책

### 버전 형식
- MAJOR.MINOR.PATCH (예: 1.0.0)

### 릴리스 기준
- **MAJOR**: 게임 시스템의 대규모 변경
- **MINOR**: 새로운 기능 추가
- **PATCH**: 버그 수정 및 성능 개선

---

**최종 업데이트**: 2025-12-07
