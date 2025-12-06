# Minecraft Manhunt Plugin v1.1 - 업데이트 기획서

**작성일**: 2025년 12월 7일  
**버전**: 1.1.0  
**대상 버전**: Minecraft 1.21.10 (Spigot/Paper)  

---

## 📋 목차

1. [개요](#1-개요)
2. [핵심 변경 사항](#2-핵심-변경-사항)
3. [기능 상세 명세](#3-기능-상세-명세)
4. [권한 시스템](#4-권한-시스템)
5. [UI/UX 개선](#5-ui--ux-개선)
6. [구현 계획](#6-구현-계획)
7. [데이터베이스 스키마](#7-데이터베이스-스키마)
8. [테스트 케이스](#8-테스트-케이스)

---

## 1. 개요

### 1.1 현 상황 분석

**v1.0의 문제점**:
- 명령어 자동완성 없음 (명령어 기억해야 함)
- 권한 관리 미흡 (OP 구분 없음)
- GUI가 팀 선택만 가능 (설정 관리 불가)
- 관리자가 플레이어 팀을 일일이 명령어로 변경해야 함
- 게임 현황 확인이 명령어 기반 (시각적 정보 부족)

### 1.2 v1.1 목표

```
1차 목표: 사용자 경험(UX) 개선
  - 명령어 자동완성 추가
  - 관리 GUI 대시보드 구현
  
2차 목표: 권한 관리 강화
  - OP만 설정/팀 변경 가능하도록 제한
  - 일반 플레이어는 팀 선택만 가능
  
3차 목표: 관리자 편의성 극대화
  - 모든 플레이어 팀 관리 GUI
  - 게임 설정 GUI
  - 게임 현황 대시보드
```

### 1.3 버전 정보

| 항목 | v1.0 | v1.1 |
|------|------|------|
| 기본 게임 기능 | ✅ 완성 | ✅ 유지 |
| 명령어 시스템 | ✅ 완성 | ✨ 자동완성 추가 |
| 권한 시스템 | ⚠️ 기본만 | ✨ 강화 |
| GUI 메뉴 | ⚠️ 팀 선택만 | ✨ 전면 확대 |
| 관리 기능 | ❌ 없음 | ✨ 신규 |

---

## 2. 핵심 변경 사항

### 2.1 명령어 자동완성 (Tab Completion)

#### 기능 설명
- 사용자가 `/manhunt` 입력 후 TAB 키를 누르면 가능한 명령어 자동 제시
- 권한에 따라 보이는 명령어 제한
- 모든 명령어에서 추가 파라미터도 자동완성

#### 자동완성 규칙

```
일반 플레이어 입력 시:
/manhunt [TAB]
  → join, leave, role, list, status, menu, help

관리자(OP) 입력 시:
/manhunt [TAB]
  → join, leave, role, list, status, menu, help, start, stop, pause, resume, reset, config, admin_menu

/manhunt role [TAB]
  → runner, hunter, spectator

/manhunt config [TAB]
  → get, set, reload, list
```

#### 구현 클래스
- **`TabCompleter` 인터페이스 구현**
  - 클래스명: `ManhuntTabCompleter`
  - 위치: `com.example.manhunt.command.ManhuntTabCompleter`

---

### 2.2 권한 시스템 강화

#### 2.2.1 권한 계층

```
┌─────────────────────────────────────────┐
│       OP / 관리자 (Operator)             │
│  - 모든 명령어 사용 가능                  │
│  - 설정 변경 가능                        │
│  - 플레이어 팀 강제 변경 가능              │
│  - 관리자 GUI 접근 가능                  │
└─────────────────────────────────────────┘
         ▲
         │
┌─────────────────────────────────────────┐
│    일반 플레이어 (Player)                │
│  - 게임 참가/탈퇴                        │
│  - 자신의 팀 선택 (역할 변경)             │
│  - 게임 상태 확인                        │
│  - 플레이어 메뉴 GUI만 접근 가능         │
└─────────────────────────────────────────┘
```

#### 2.2.2 권한 정의 (plugin.yml)

```yaml
permissions:
  manhunt.admin:
    description: Admin access to all commands
    default: op
    
  manhunt.play:
    description: Permission to play manhunt
    default: true
    
  manhunt.config:
    description: Permission to change game config
    default: op
    
  manhunt.admin.menu:
    description: Permission to access admin management menu
    default: op
```

#### 2.2.3 권한 검증 로직

| 기능 | 필요 권한 | 검증 위치 |
|------|---------|---------|
| 게임 시작 | `manhunt.admin` | ManhuntCommand |
| 게임 종료 | `manhunt.admin` | ManhuntCommand |
| 설정 변경 | `manhunt.config` | ManhuntCommand |
| 플레이어 팀 강제 변경 | `manhunt.admin` | AdminMenu |
| 자신의 팀 변경 | `manhunt.play` | PlayerMenu |
| 관리자 GUI | `manhunt.admin.menu` | MenuManager |

---

### 2.3 관리자 GUI 대시보드

#### 2.3.1 메뉴 구조

```
관리자 메인 메뉴 (6×9 인벤토리)
│
├─ [1번 슬롯] 플레이어 관리
│   └─ 플레이어 팀 변경 메뉴
│
├─ [2번 슬롯] 게임 설정
│   └─ 게임 설정 수정 메뉴
│
├─ [3번 슬롯] 게임 현황
│   └─ 게임 상태/플레이어 현황
│
├─ [4번 슬롯] 게임 제어
│   ├─ 게임 시작
│   ├─ 게임 종료
│   ├─ 게임 일시정지
│   └─ 게임 재개
│
├─ [5번 슬롯] 통계/로그
│   └─ 게임 통계 조회
│
└─ [9번 슬롯] 돌아가기
```

#### 2.3.2 각 메뉴 상세

**① 플레이어 관리 메뉴 (9×3 인벤토리)**
```
▼ 플레이어 관리
│
├─ 플레이어 1
│  ├─ 이름: Player1
│  ├─ 현재 팀: RUNNER
│  ├─ [변경] 버튼 (역할 선택 서브메뉴)
│  └─ [추방] 버튼
│
├─ 플레이어 2
│  ├─ 이름: Player2
│  ├─ 현재 팀: HUNTER
│  ├─ [변경] 버튼
│  └─ [추방] 버튼
│
└─ [이전페이지] [다음페이지] 네비게이션
```

**② 게임 설정 메뉴 (9×3 인벤토리)**
```
▼ 게임 설정
│
├─ 게임 시간: 30분
│  └─ [+5] [-5] [수정] 버튼
│
├─ 헌터 기본 목숨: 3
│  └─ [+1] [-1] [수정] 버튼
│
├─ 러너 기본 목숨: 1
│  └─ [+1] [-1] [수정] 버튼
│
├─ 월드보더 활성화: ON
│  └─ [토글] 버튼
│
├─ 사망자 팀 채팅: ON
│  └─ [토글] 버튼
│
└─ [저장] [취소] 버튼
```

**③ 게임 현황 메뉴 (9×3 인벤토리)**
```
▼ 게임 현황
│
├─ 게임 상태: RUNNING
├─ 경과 시간: 10분 30초
├─ 남은 시간: 19분 30초
│
├─ 러너 팀 (1명)
│  └─ Player1 ❤❤❤
│
├─ 헌터 팀 (2명)
│  ├─ Player2 ❤❤❤
│  └─ Player3 ❤❤❤
│
└─ 관전자 (1명)
   └─ Player4
```

**④ 게임 제어 메뉴 (9×3 인벤토리)**
```
▼ 게임 제어
│
├─ [🔴 게임 시작] - 현재 상태: 대기중
├─ [⏸️  게임 일시정지] - 현재 상태: 진행중
├─ [▶️  게임 재개] - 현재 상태: 일시정지
├─ [⏹️  게임 종료] - 모든 상태
└─ [🔄 게임 초기화] - 게임 종료 후
```

---

## 3. 기능 상세 명세

### 3.1 명령어 시스템 개선

#### 3.1.1 기존 명령어 (v1.0 유지)

```
/manhunt help              - 도움말 표시
/manhunt join              - 게임 참가
/manhunt leave             - 게임 탈퇴
/manhunt role <역할>        - 자신의 역할 변경
/manhunt list              - 플레이어 목록
/manhunt status            - 게임 상태 확인
/manhunt menu              - 플레이어 메뉴 열기
/manhunt start             - 게임 시작 (OP)
/manhunt stop              - 게임 종료 (OP)
/manhunt pause             - 게임 일시정지 (OP)
/manhunt resume            - 게임 재개 (OP)
/manhunt reset             - 게임 초기화 (OP)
/manhunt config            - 설정 관리 (OP)
```

#### 3.1.2 신규 명령어 (v1.1)

```
/manhunt admin.menu        - 관리자 메뉴 열기 (OP)
/manhunt admin.team <플레이어> <역할>  - 플레이어 팀 강제 변경 (OP)
/manhunt admin.kick <플레이어>         - 플레이어 추방 (OP)
```

#### 3.1.3 자동완성 예시

```
일반 플레이어:
> /manhunt [TAB]
  join, leave, role, list, status, menu, help

관리자:
> /manhunt [TAB]
  join, leave, role, list, status, menu, help, start, stop, pause, resume, reset, config, admin.menu

> /manhunt admin.team [TAB]
  Player1, Player2, Player3, Player4

> /manhunt admin.team Player1 [TAB]
  runner, hunter, spectator, deceased
```

---

### 3.2 GUI 개선사항

#### 3.2.1 기존 GUI (v1.0 유지)

**플레이어 메뉴 (역할 선택)**
```
┌─ 역할 선택 ─────────────────┐
│                              │
│  🔴 러너    🔵 헌터    ⚪ 관전 │
│                              │
│      (목숨 표시)              │
│                              │
└──────────────────────────────┘
```

#### 3.2.2 신규 GUI (v1.1)

**관리자 메뉴 (대시보드)**
- 6×9 크기 인벤토리
- 메인 관리 화면
- 플레이어별 팀 관리 가능
- 게임 설정 직접 수정
- 게임 상태 실시간 표시

**플레이어 리스트 (페이지 네비게이션)**
- 한 페이지당 최대 8명
- 이전/다음 페이지 네비게이션
- 각 플레이어별 정보 표시

---

### 3.3 권한 검증 로직

#### 3.3.1 OP 권한 확인

```java
// 현재 구현
public boolean isAdmin(Player player) {
    return player.isOp();
}

// v1.1에서는 권한 플러그인 호환성도 고려
public boolean hasPermission(Player player, String permission) {
    return player.hasPermission(permission);
}
```

#### 3.3.2 명령어별 권한 검증

```java
// 예: /manhunt start 명령어
if (!player.hasPermission("manhunt.admin")) {
    player.sendMessage("§c권한이 없습니다.");
    return;
}

// 예: /manhunt role 명령어 (플레이어 변경)
if (!player.hasPermission("manhunt.play")) {
    player.sendMessage("§c게임에 참가할 권한이 없습니다.");
    return;
}
```

---

## 4. 권한 시스템

### 4.1 권한 계층도

```
manhunt.*                          (모든 권한)
├─ manhunt.admin                   (관리자 권한)
│  ├─ manhunt.admin.menu           (관리자 메뉴 접근)
│  ├─ manhunt.admin.control        (게임 제어 명령어)
│  └─ manhunt.admin.manage         (플레이어 관리)
│
├─ manhunt.play                    (플레이 권한)
│  ├─ manhunt.play.join            (게임 참가)
│  ├─ manhunt.play.leave           (게임 탈퇴)
│  └─ manhunt.play.menu            (플레이어 메뉴)
│
└─ manhunt.config                  (설정 관리)
   ├─ manhunt.config.get           (설정 조회)
   ├─ manhunt.config.set           (설정 수정)
   └─ manhunt.config.reload        (설정 재로드)
```

### 4.2 plugin.yml 권한 정의

```yaml
permissions:
  manhunt.*:
    description: All manhunt permissions
    default: false
    children:
      manhunt.admin: true
      manhunt.play: true
      
  manhunt.admin:
    description: Administrator permissions
    default: op
    children:
      manhunt.admin.menu: true
      manhunt.admin.control: true
      manhunt.admin.manage: true
      
  manhunt.admin.menu:
    description: Access to admin management menu
    default: op
    
  manhunt.admin.control:
    description: Control game (start/stop/pause/resume)
    default: op
    
  manhunt.admin.manage:
    description: Manage players (team change/kick)
    default: op
    
  manhunt.play:
    description: Permission to play manhunt
    default: true
    children:
      manhunt.play.join: true
      manhunt.play.leave: true
      manhunt.play.menu: true
      
  manhunt.play.join:
    description: Join game
    default: true
    
  manhunt.play.leave:
    description: Leave game
    default: true
    
  manhunt.play.menu:
    description: Access player menu
    default: true
    
  manhunt.config:
    description: Manage configuration
    default: op
    children:
      manhunt.config.get: true
      manhunt.config.set: true
      manhunt.config.reload: true
```

---

## 5. UI/UX 개선

### 5.1 명령어 프롬프트 개선

#### 현재 상태 (v1.0)
```
/manhunt [?]
```
→ 사용자가 명령어를 모두 외워야 함

#### 개선 상태 (v1.1)
```
/manhunt [TAB]
→ join, leave, role, list, status, menu, help, start (OP), stop (OP), ...

/manhunt admin [TAB]
→ menu, team, kick, ...

/manhunt admin.team Player1 [TAB]
→ runner, hunter, spectator, deceased
```

### 5.2 메뉴 네비게이션

#### 메인 메뉴 흐름

```
┌─────────────────────────────┐
│  일반 플레이어 메인           │
├─────────────────────────────┤
│ /manhunt menu               │
│                             │
│ [역할 선택]  [현황 확인]     │
│                             │
│ [도움말]     [설정(제한됨)]   │
└─────────────────────────────┘

┌─────────────────────────────┐
│  관리자 메인                 │
├─────────────────────────────┤
│ /manhunt admin.menu         │
│                             │
│ [플레이어 관리] [게임 제어]  │
│ [설정 수정]    [현황 대시보드]│
│ [통계/로그]    [도움말]      │
└─────────────────────────────┘
```

### 5.3 정보 표시 개선

#### 게임 현황 표시

**기존 (명령어)**
```
/manhunt status
→ 콘솔 텍스트 출력만
```

**개선 (GUI)**
```
GUI에서 실시간으로:
- 남은 시간 (진행 바로 표시)
- 각 팀의 플레이어 목록
- 각 플레이어의 목숨 상태
- 게임 상태 (컬러 코딩)
```

---

## 6. 구현 계획

### 6.1 신규 클래스 목록

#### 6.1.1 명령어 자동완성
- **`ManhuntTabCompleter`** (new)
  - 위치: `com.example.manhunt.command`
  - 기능: 모든 `/manhunt` 명령어의 자동완성 제공
  - 메서드: `onTabComplete(CommandSender, Command, String, String[])`

#### 6.1.2 관리자 메뉴
- **`AdminMenuManager`** (new)
  - 위치: `com.example.manhunt.gui`
  - 기능: 관리자 메뉴 생명주기 관리
  - 메서드: `openAdminMenu(Player)`, `closeAdminMenu(Player)`

- **`AdminMenu`** (new)
  - 위치: `com.example.manhunt.gui`
  - 기능: 관리자 메인 메뉴 UI 생성
  - 슬롯: 6×9 인벤토리 (54개 슬롯)

- **`PlayerManagementMenu`** (new)
  - 위치: `com.example.manhunt.gui`
  - 기능: 플레이어 팀 관리 메뉴
  - 기능: 페이지 네비게이션 지원

- **`GameSettingsMenu`** (new)
  - 위치: `com.example.manhunt.gui`
  - 기능: 게임 설정 수정 메뉴
  - 기능: 설정값 증감 버튼

- **`GameStatusMenu`** (new)
  - 위치: `com.example.manhunt.gui`
  - 기능: 게임 현황 대시보드
  - 기능: 실시간 정보 표시

- **`AdminInventoryClickListener`** (new)
  - 위치: `com.example.manhunt.listener`
  - 기능: 관리자 메뉴 클릭 이벤트 처리

#### 6.1.3 권한 관리
- **`PermissionManager`** (new, 확장)
  - 위치: `com.example.manhunt.util`
  - 기능: 권한 관리 및 검증
  - 메서드:
    - `isAdmin(Player)`
    - `hasPermission(Player, String)`
    - `canManageTeam(Player)`
    - `canAccessAdminMenu(Player)`

#### 6.1.4 신규 명령어 핸들러
- **`ManhuntCommand`** 확장
  - `handleAdminMenu(Player)` (new)
  - `handleAdminTeam(Player, String[])` (new)
  - `handleAdminKick(Player, String[])` (new)

### 6.2 수정할 기존 클래스

#### 6.2.1 명령어 처리
- **`ManhuntCommand.java`**
  - `onCommand()` 메서드 확장
  - 신규 명령어 핸들러 추가
  - 권한 검증 강화

- **`ManhuntPlugin.java`**
  - `TabCompleter` 등록
  - `AdminInventoryClickListener` 등록

#### 6.2.2 메뉴 관리
- **`MenuManager.java`**
  - `openAdminMenu()` 메서드 추가
  - 관리자 메뉴 생명주기 관리

- **`InventoryClickListener.java`**
  - 관리자 메뉴 클릭 처리 분기 추가

#### 6.2.3 유틸리티
- **`PermissionUtil.java`** 확장
  - 더 세밀한 권한 검증 메서드 추가

#### 6.2.4 설정
- **`plugin.yml`**
  - 신규 권한 정의 추가
  - 신규 명령어 등록

### 6.3 클래스 다이어그램

```
ManhuntPlugin
├── ManhuntCommand (확장)
│   ├── handleAdminMenu() (new)
│   ├── handleAdminTeam() (new)
│   └── handleAdminKick() (new)
├── ManhuntTabCompleter (new)
│   └── onTabComplete()
└── AdminInventoryClickListener (new)
    └── onInventoryClick()

MenuManager
├── openPlayerMenu()
└── openAdminMenu() (new)

AdminMenuManager (new)
├── AdminMenu (new)
├── PlayerManagementMenu (new)
├── GameSettingsMenu (new)
└── GameStatusMenu (new)

PermissionManager
├── isAdmin()
├── hasPermission() (확장)
├── canManageTeam() (new)
└── canAccessAdminMenu() (new)
```

---

## 7. 데이터베이스 스키마

### 7.1 메뉴 상태 추적

```java
// AdminMenuState.java (new)
public class AdminMenuState {
    private Player admin;
    private AdminMenuType type;        // MAIN, PLAYER_MANAGEMENT, SETTINGS, ...
    private int currentPage;           // 페이지 네비게이션용
    private List<Player> displayPlayers; // 현재 보여주는 플레이어 목록
    private Map<String, Object> editingData; // 수정 중인 설정값
}
```

### 7.2 설정 변경 이력 (선택사항)

```yaml
# 향후 로그 시스템 추가 시
logs:
  - timestamp: 2025-12-07T04:00:00Z
    admin: player_name
    action: START_GAME
    details: {}
  - timestamp: 2025-12-07T04:05:00Z
    admin: player_name
    action: TEAM_CHANGE
    details:
      player: target_player
      from_role: RUNNER
      to_role: HUNTER
```

---

## 8. 테스트 케이스

### 8.1 명령어 자동완성 테스트

| # | 시나리오 | 입력 | 예상 결과 | 상태 |
|---|---------|------|---------|------|
| TC1-1 | 일반 플레이어 탭완성 | `/manhunt [TAB]` | join, leave, role, list, status, menu, help 표시 | [ ] |
| TC1-2 | OP 플레이어 탭완성 | `/manhunt [TAB]` | join, leave, role, ..., start, stop, ..., admin.menu 표시 | [ ] |
| TC1-3 | 역할 파라미터 탭완성 | `/manhunt role [TAB]` | runner, hunter, spectator 표시 | [ ] |
| TC1-4 | 플레이어 이름 탭완성 | `/manhunt admin.team [TAB]` | 게임 참여 플레이어 목록 표시 | [ ] |

### 8.2 권한 검증 테스트

| # | 시나리오 | 사용자 | 명령어 | 예상 결과 | 상태 |
|---|---------|-------|--------|---------|------|
| TC2-1 | OP이 게임 시작 | OP | `/manhunt start` | ✅ 게임 시작 | [ ] |
| TC2-2 | 일반 플레이어가 게임 시작 | Player | `/manhunt start` | ❌ 권한 없음 메시지 | [ ] |
| TC2-3 | 일반 플레이어가 팀 변경 | Player | `/manhunt role runner` | ✅ 팀 변경 | [ ] |
| TC2-4 | OP가 플레이어 팀 변경 | OP | `/manhunt admin.team Player1 hunter` | ✅ 팀 변경 | [ ] |
| TC2-5 | 일반 플레이어가 설정 메뉴 접근 | Player | `/manhunt admin.menu` | ❌ 권한 없음 | [ ] |

### 8.3 GUI 기능 테스트

| # | 시나리오 | 액션 | 예상 결과 | 상태 |
|---|---------|------|---------|------|
| TC3-1 | OP이 관리자 메뉴 열기 | OP `/manhunt admin.menu` | 54슬롯 인벤토리 열림 | [ ] |
| TC3-2 | 플레이어 관리 메뉴 선택 | 슬롯 1 클릭 | 플레이어 목록 표시 | [ ] |
| TC3-3 | 플레이어 페이지 네비게이션 | [다음페이지] 클릭 | 다음 플레이어 그룹 표시 | [ ] |
| TC3-4 | 플레이어 팀 변경 | 플레이어 우클릭 → 역할 선택 | 팀 변경 완료 | [ ] |
| TC3-5 | 게임 설정 변경 | 슬롯 2 클릭 → 시간 +5분 | 설정 저장 | [ ] |
| TC3-6 | 게임 현황 확인 | 슬롯 3 클릭 | 실시간 게임 정보 표시 | [ ] |

### 8.4 통합 테스트

| # | 시나리오 | 단계 | 예상 결과 | 상태 |
|---|---------|------|---------|------|
| TC4-1 | 게임 시작 워크플로우 | 1. OP가 관리자 메뉴 열기<br>2. 플레이어 관리에서 팀 지정<br>3. 설정 메뉴에서 게임 시간 설정<br>4. 게임 제어에서 시작 | 모든 설정 적용되어 게임 시작 | [ ] |
| TC4-2 | 게임 중 팀 변경 | 1. 게임 진행 중<br>2. OP가 플레이어 팀 변경<br>3. 플레이어에게 알림 | 팀 변경 완료, 플레이어에게 메시지 전송 | [ ] |

---

## 9. 구현 순서

### Phase 1: 기반 구축 (1-2일)
1. `ManhuntTabCompleter` 구현
2. `PermissionManager` 확장
3. `plugin.yml` 권한 정의 추가

### Phase 2: 명령어 확장 (1-2일)
4. `ManhuntCommand` 신규 명령어 핸들러 추가
5. 명령어 권한 검증 로직 추가

### Phase 3: 관리자 GUI 구현 (3-4일)
6. `AdminMenu` 기본 구조 구현
7. `PlayerManagementMenu` 구현 + 페이지 네비게이션
8. `GameSettingsMenu` 구현
9. `GameStatusMenu` 구현
10. `AdminInventoryClickListener` 구현

### Phase 4: 통합 & 테스트 (2-3일)
11. 모든 컴포넌트 통합
12. 권한 검증 테스트
13. GUI 기능 테스트
14. 통합 테스트

### Phase 5: 최적화 & 문서화 (1일)
15. 성능 최적화
16. README 업데이트
17. 변경 로그 작성

---

## 10. 변경 로그

### v1.1.0 (2025-12-07)

#### 추가 (Added)
- ✨ 명령어 자동완성 (Tab Completion) 기능
- ✨ 관리자 메뉴 대시보드 (54-슬롯 인벤토리)
- ✨ 플레이어 팀 관리 GUI
- ✨ 게임 설정 GUI
- ✨ 게임 현황 대시보드
- ✨ 신규 명령어: `/manhunt admin.menu`, `/manhunt admin.team`, `/manhunt admin.kick`
- ✨ 향상된 권한 시스템 (5단계 권한 계층)

#### 변경 (Changed)
- 🔄 권한 검증 로직 강화
- 🔄 GUI 메뉴 시스템 확대
- 🔄 plugin.yml 권한 정의 재구성

#### 제거 (Removed)
- 없음

#### 고정 (Fixed)
- 없음

---

## 11. 부록

### A. FAQ

**Q1: 관리자가 아닌 플레이어가 설정을 바꿀 수 있나요?**
- A: 아니요. `/manhunt admin.menu`는 OP만 접근 가능합니다. 일반 플레이어는 `/manhunt menu`로만 자신의 팀을 선택할 수 있습니다.

**Q2: 게임 진행 중에 플레이어 팀을 바꿀 수 있나요?**
- A: 예. 관리자는 언제든지 `/manhunt admin.team <플레이어> <역할>` 또는 관리자 메뉴에서 플레이어의 팀을 변경할 수 있습니다.

**Q3: 여러 관리자가 동시에 메뉴를 열 수 있나요?**
- A: 예. 각 플레이어마다 독립적인 메뉴 인스턴스가 생성되므로 동시에 여러 관리자가 메뉴를 사용할 수 있습니다.

### B. 기술 참고

**권한 검증 흐름**
```
사용자 명령어 입력
    ↓
ManhuntCommand.onCommand() 호출
    ↓
권한 검증 (hasPermission)
    ↓
권한 있음 → 명령어 실행
권한 없음 → 에러 메시지 출력
```

**GUI 메뉴 흐름**
```
/manhunt admin.menu 입력
    ↓
AdminMenuManager.openAdminMenu(Player) 호출
    ↓
AdminMenu 인벤토리 생성
    ↓
플레이어에게 인벤토리 열기
    ↓
클릭 이벤트 → AdminInventoryClickListener 처리
```

### C. 관련 파일

| 파일 | 용도 |
|------|------|
| `plugin.yml` | 플러그인 메타데이터, 권한 정의 |
| `ManhuntCommand.java` | 명령어 라우팅 |
| `ManhuntTabCompleter.java` | 자동완성 (신규) |
| `AdminMenuManager.java` | 관리자 메뉴 관리 (신규) |
| `PermissionManager.java` | 권한 검증 (확장) |

---

**문서 작성 완료**  
**다음 단계**: 개발 시작

