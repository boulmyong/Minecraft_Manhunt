# Minecraft Manhunt 플러그인 개발 기획서

## 1. 개발 개요

### 1.1 목표
- 완벽한 Runner/Hunter/Spectator/Deceased 역할 시스템 구현
- 다양한 게임 설정 옵션 지원
- 설정 파일과 인게임 메뉴의 양방향 동기화
- 안정적이고 확장 가능한 플러그인 개발

### 1.2 개발 환경
- **Java 버전**: Java 21
- **Minecraft 버전**: 1.21.1
- **플랫폼**: Spigot/Paper
- **빌드 도구**: Maven
- **버전 관리**: Git

---

## 2. 핵심 클래스 구조

### 2.1 Role/Player 관리 모듈

```
├── player/
│   ├── ManhuntPlayer.java           # 플레이어 기본 정보 및 역할 관리
│   ├── PlayerRole.java              # 역할 ENUM (RUNNER, HUNTER, SPECTATOR, DECEASED)
│   ├── PlayerManager.java           # 플레이어 전체 관리
│   ├── RunnerData.java              # Runner 특화 데이터 (lives, position 등)
│   ├── HunterData.java              # Hunter 특화 데이터 (lives, spawn point 등)
│   └── PlayerEventHandler.java      # 플레이어 이벤트 처리
```

### 2.2 게임 상태 관리 모듈

```
├── game/
│   ├── GameManager.java             # 게임 라이프사이클 관리
│   ├── GameState.java               # 게임 상태 ENUM (WAITING, RUNNING, PAUSED, ENDED)
│   ├── GameSession.java             # 현재 게임 세션 정보
│   ├── GameTimer.java               # 게임 시간 관리 및 카운트다운
│   └── GameEventListener.java       # 게임 이벤트 리스너
```

### 2.3 설정 및 데이터 저장 모듈

```
├── config/
│   ├── ConfigManager.java           # 전체 설정 관리
│   ├── GameConfig.java              # 게임 설정 (duration, lives, etc.)
│   ├── PlayerConfig.java            # 플레이어 설정 저장/로드
│   ├── ConfigLoader.java            # YAML 파일 로드
│   └── ConfigSaver.java             # YAML 파일 저장 (자동 동기화)
```

### 2.4 명령어 시스템

```
├── command/
│   ├── ManhuntCommand.java          # 메인 명령어 처리기
│   ├── commands/
│   │   ├── StartCommand.java        # /manhunt start
│   │   ├── StopCommand.java         # /manhunt stop
│   │   ├── RoleCommand.java         # /manhunt role <role>
│   │   ├── ListCommand.java         # /manhunt list
│   │   ├── StatusCommand.java       # /manhunt status
│   │   ├── ConfigCommand.java       # /manhunt config
│   │   └── MenuCommand.java         # /manhunt menu (인게임 메뉴)
│   └── CommandValidator.java        # 명령어 권한/인자 검증
```

### 2.5 인게임 메뉴 시스템

```
├── gui/
│   ├── MenuManager.java             # 메뉴 관리
│   ├── MainMenu.java                # 메인 메뉴
│   ├── RoleSelectionMenu.java       # 역할 선택 메뉴
│   ├── GameSettingsMenu.java        # 게임 설정 메뉴
│   ├── PlayerListMenu.java          # 플레이어 목록 메뉴
│   └── InventoryClickListener.java  # 인벤토리 클릭 이벤트
```

### 2.6 채팅 및 메시지 시스템

```
├── chat/
│   ├── ChatManager.java             # 채팅 필터링 및 라우팅
│   ├── ChatType.java                # 채팅 타입 ENUM (GLOBAL, TEAM, DECEASED)
│   ├── DeceasedChatHandler.java     # Deceased 팀 채팅
│   ├── ChatEventListener.java       # 채팅 이벤트 리스너
│   └── ChatFormatter.java           # 채팅 포맷팅
```

### 2.7 유틸리티 모듈

```
├── util/
│   ├── MessageUtil.java             # 메시지 포맷팅 및 전송
│   ├── ColorUtil.java               # 색상 코드 관리
│   ├── LocationUtil.java            # 위치 관련 유틸
│   ├── PermissionUtil.java          # 권한 검증
│   ├── ConfigUtil.java              # 설정 파일 유틸
│   └── LoggerUtil.java              # 로깅
```

### 2.8 이벤트 리스너

```
├── listener/
│   ├── PlayerDeathListener.java     # 플레이어 사망 이벤트
│   ├── PlayerJoinListener.java      # 플레이어 입장 이벤트
│   ├── PlayerQuitListener.java      # 플레이어 퇴장 이벤트
│   ├── PlayerRespawnListener.java   # 플레이어 리스폰 이벤트
│   ├── PlayerDamageListener.java    # 플레이어 데미지 이벤트
│   ├── BlockBreakListener.java      # 블록 파괴 이벤트
│   └── GameEventListener.java       # 게임 라이프사이클 이벤트
```

### 2.9 메인 플러그인 클래스

```
├── ManhuntPlugin.java               # 플러그인 메인 클래스
├── ManhuntCommand.java              # 명령어 라우터
└── ManhuntListener.java             # 기본 이벤트 핸들러
```

---

## 3. 개발 단계별 계획

### Phase 1: 기초 설정 및 구조 (1주)
**목표**: 프로젝트 기본 구조 구축

#### Tasks
- [x] Maven 프로젝트 설정
- [x] 기본 플러그인 클래스 생성
- [ ] PlayerRole 및 PlayerManager 클래스 생성
- [ ] 기본 명령어 프레임워크 완성
- [ ] 설정 파일(plugin.yml) 확정

**Deliverable**: 기본 클래스 구조 완성

---

### Phase 2: 역할 시스템 구현 (2주)
**목표**: Runner, Hunter, Spectator, Deceased 역할 완벽 구현

#### Tasks
- [ ] PlayerRole ENUM 정의
- [ ] ManhuntPlayer 클래스 구현
- [ ] RunnerData 클래스 구현
- [ ] HunterData 클래스 구현
- [ ] PlayerManager 클래스 구현
- [ ] 역할 전환 로직 구현
- [ ] Deceased 채팅 기능 구현
- [ ] 단위 테스트 작성

**Deliverable**: 완전한 역할 관리 시스템

---

### Phase 3: 게임 상태 관리 (2주)
**목표**: 게임 라이프사이클 및 상태 관리

#### Tasks
- [ ] GameState ENUM 정의 (WAITING, RUNNING, PAUSED, ENDED)
- [ ] GameManager 클래스 구현
- [ ] GameSession 클래스 구현
- [ ] GameTimer 클래스 구현
- [ ] 게임 시작/중지/일시정지/재개 로직
- [ ] 승리 조건 판정 로직
- [ ] 단위 테스트 작성

**Deliverable**: 안정적인 게임 상태 관리 시스템

---

### Phase 4: 설정 시스템 (1.5주)
**목표**: YAML 기반 설정 파일 및 동기화

#### Tasks
- [ ] ConfigManager 클래스 구현
- [ ] GameConfig 클래스 구현
- [ ] ConfigLoader 구현 (YAML 읽기)
- [ ] ConfigSaver 구현 (YAML 쓰기)
- [ ] 설정 파일 템플릿 작성 (config.yml)
- [ ] 인게임 설정 변경 시 파일 자동 동기화
- [ ] 플레이어별 설정 저장/로드
- [ ] 통합 테스트 작성

**Deliverable**: 완전한 설정 관리 및 동기화 시스템

---

### Phase 5: 명령어 시스템 (2주)
**목표**: 모든 인게임 명령어 구현

#### Tasks
- [ ] ManhuntCommand 라우터 개선
- [ ] StartCommand 구현
- [ ] StopCommand 구현
- [ ] RoleCommand 구현
- [ ] ListCommand 구현
- [ ] StatusCommand 구현
- [ ] ConfigCommand 구현
- [ ] CommandValidator 구현
- [ ] 권한 검증 로직
- [ ] 명령어 헬프 메시지
- [ ] 단위 테스트 작성

**Deliverable**: 완전한 명령어 시스템

---

### Phase 6: 인게임 메뉴 (2.5주)
**목표**: GUI 기반 인게임 메뉴 시스템

#### Tasks
- [ ] MenuManager 클래스 구현
- [ ] MainMenu 구현 (역할 선택, 게임 설정, 플레이어 목록)
- [ ] RoleSelectionMenu 구현
- [ ] GameSettingsMenu 구현
- [ ] PlayerListMenu 구현
- [ ] InventoryClickListener 구현
- [ ] 메뉴 네비게이션 로직
- [ ] 메뉴 디자인 및 레이아웃
- [ ] 통합 테스트 작성

**Deliverable**: 직관적인 GUI 기반 메뉴 시스템

---

### Phase 7: 채팅 시스템 (1.5주)
**목표**: 팀 채팅 및 Deceased 채팅 구현

#### Tasks
- [ ] ChatManager 클래스 구현
- [ ] ChatType ENUM 정의
- [ ] DeceasedChatHandler 구현
- [ ] 팀별 채팅 필터링 로직
- [ ] ChatEventListener 구현
- [ ] 채팅 토글 기능 (설정 파일)
- [ ] ChatFormatter 구현
- [ ] 단위 테스트 작성

**Deliverable**: 완전한 채팅 필터링 시스템

---

### Phase 8: 이벤트 처리 (2주)
**목표**: 모든 게임 이벤트 처리

#### Tasks
- [ ] PlayerDeathListener 구현
- [ ] PlayerJoinListener 구현
- [ ] PlayerQuitListener 구현
- [ ] PlayerRespawnListener 구현
- [ ] PlayerDamageListener 구현
- [ ] BlockBreakListener 구현
- [ ] 게임 규칙 적용 로직
- [ ] 단위/통합 테스트 작성

**Deliverable**: 완전한 이벤트 처리 시스템

---

### Phase 9: 유틸리티 및 최적화 (1주)
**목표**: 유틸리티 클래스 및 성능 최적화

#### Tasks
- [ ] MessageUtil 구현
- [ ] ColorUtil 구현
- [ ] LocationUtil 구현
- [ ] PermissionUtil 구현
- [ ] ConfigUtil 구현
- [ ] LoggerUtil 구현
- [ ] 메모리 최적화
- [ ] 캐싱 메커니즘 추가
- [ ] 성능 테스트

**Deliverable**: 최적화된 유틸리티 모듈

---

### Phase 10: 테스트 및 버그 수정 (1.5주)
**목표**: 종합 테스트 및 버그 수정

#### Tasks
- [ ] 모든 단위 테스트 작성
- [ ] 통합 테스트 작성
- [ ] 수동 테스트 (멀티플레이 환경)
- [ ] 성능 테스트
- [ ] 버그 수정
- [ ] 코드 리뷰

**Deliverable**: 안정적인 베타 버전

---

### Phase 11: 문서화 및 최종 배포 (1주)
**목표**: 완벽한 문서화 및 배포

#### Tasks
- [ ] API 문서 작성
- [ ] 사용자 가이드 작성
- [ ] 관리자 설정 가이드
- [ ] 개발자 가이드
- [ ] README 업데이트
- [ ] JAR 파일 최종 빌드
- [ ] 배포

**Deliverable**: 완성된 플러그인 v1.0

---

## 4. 설정 파일 구조 (config.yml)

```yaml
game:
  # 게임 지속 시간 (초)
  duration: 1800
  
  # Hunter 기본 목숨 수
  hunter_default_lives: 3
  
  # Runner 기본 목숨 수
  runner_default_lives: 1
  
  # 월드보더 설정
  world_border:
    enabled: true
    size: 1000

chat:
  # Deceased 팀 채팅 활성화
  deceased_chat_enabled: true
  
  # 팀 채팅 활성화
  team_chat_enabled: true

features:
  # 게임 시간 표시
  show_game_timer: true
  
  # 참가자 목록 표시
  show_player_list: true
  
  # 게임 통계 표시
  show_statistics: true

# 플레이어별 저장 데이터
players: {}
```

---

## 5. 주요 기능 구현 사항

### 5.1 역할 시스템
- Runner: 기본 1개 목숨, 사망 시 Deceased 전환
- Hunter: 목숨 조절 가능, 목숨 소진 시 Deceased 전환
- Spectator: 순수 관전 전용
- Deceased: 자동 관전 모드로 전환, 팀 채팅 가능

### 5.2 게임 설정 동기화
- 인게임 설정 변경 시 자동으로 config.yml에 반영
- 서버 재시작 시 config.yml에서 설정 로드
- 플레이어별 설정 저장

### 5.3 Deceased 채팅
- Deceased 플레이어끼리만 대화 가능
- Spectator와는 채팅 공유 안 함
- ON/OFF 설정 가능

### 5.4 인게임 메뉴
- GUI 기반 메뉴 시스템
- 역할 선택, 게임 설정, 플레이어 목록 등
- 명령어와 동일한 기능 제공

---

## 6. 권한 시스템

| 권한 | 설명 | 기본값 |
|------|------|--------|
| `manhunt.admin` | 모든 관리 명령어 사용 | OP |
| `manhunt.play` | 게임 참가 | 모든 플레이어 |
| `manhunt.menu` | 인게임 메뉴 접근 | 모든 플레이어 |
| `manhunt.config` | 게임 설정 변경 | OP |

---

## 7. 테스트 전략

### 7.1 단위 테스트
- 각 클래스의 개별 메서드 테스트
- JUnit 4 사용
- 80% 이상 코드 커버리지 목표

### 7.2 통합 테스트
- 모듈 간 상호작용 테스트
- 전체 게임 흐름 테스트
- 설정 파일 읽기/쓰기 테스트

### 7.3 수동 테스트
- 멀티플레이 환경에서 게임 플레이
- GUI 메뉴 동작 확인
- 채팅 필터링 동작 확인
- 이벤트 처리 동작 확인

---

## 8. 잠재적 문제 및 해결책

### 8.1 동시성 문제
- **문제**: 여러 플레이어가 동시에 명령어 실행
- **해결책**: 스레드 안전한 데이터 구조 사용, 동기화 메커니즘

### 8.2 메모리 누수
- **문제**: 게임 세션 종료 후 메모리 미해제
- **해결책**: 명시적 정리 메서드 구현, 약한 참조 사용

### 8.3 성능 저하
- **문제**: 많은 플레이어 처리 시 래그
- **해결책**: 비동기 작업, 캐싱, 배치 처리

### 8.4 설정 파일 오염
- **문제**: 파일 동시 접근으로 인한 데이터 손상
- **해결책**: 파일 잠금 메커니즘, 백업 시스템

---

## 9. 향후 계획

### v1.1
- 로그 시스템 개선
- 커스텀 이벤트 추가
- 성능 최적화

### v1.5
- 다중 게임 세션 지원
- 게임 기록 통계 시스템
- 리더보드 기능

### v2.0
- 웹 기반 관리 대시보드
- 데이터베이스 연동
- API 확장 기능

---

## 10. 개발자 가이드

### 10.1 코드 스타일
- Java 컨벤션 준수
- 메서드는 20줄 이내 유지
- 명확한 변수명 사용

### 10.2 커밋 메시지
- `[FEATURE]`: 새로운 기능
- `[FIX]`: 버그 수정
- `[REFACTOR]`: 코드 리팩토링
- `[TEST]`: 테스트 추가

### 10.3 코드 리뷰
- 모든 변경사항은 PR로 진행
- 최소 2명 이상의 리뷰 필요
- 테스트 커버리지 80% 이상 유지

---

**최종 수정 일시**: 2025-12-07  
**상태**: 개발 계획 수립 완료  
**예상 개발 기간**: 16주 (약 4개월)
