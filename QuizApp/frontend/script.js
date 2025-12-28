const questions = [
    {
        question: "What is 1 + 2?",
        options: ["1", "2", "3", "4"],
        correct: "3"
    },
    {
        question: "Which language is used for web apps?",
        options: ["Python", "JavaScript", "C++", "Java"],
        correct: "JavaScript"
    }
];

let currentIndex = 0;
let score = 0;
let timer;
let timeLeft = 10;
let correctCount = 0;
let wrongCount = 0;

document.getElementById("startBtn").onclick = () => {
    document.getElementById("start-screen").classList.add("hidden");
    document.getElementById("quiz-screen").classList.remove("hidden");
    loadQuestion();
};

function loadQuestion() {
    resetTimer();
    let q = questions[currentIndex];
    document.getElementById("question").innerText = q.question;

    let optionsDiv = document.getElementById("options");
    optionsDiv.innerHTML = "";

    q.options.forEach(opt => {
        let btn = document.createElement("button");
        btn.innerText = opt;
        btn.onclick = () => selectAnswer(opt);
        optionsDiv.appendChild(btn);
    });

    startTimer();
}

function startTimer() {
    timer = setInterval(() => {
        timeLeft--;
        document.getElementById("time").innerText = timeLeft;

        if (timeLeft === 0) {
            clearInterval(timer);
            nextQuestion();
        }
    }, 1000);
}

function resetTimer() {
    clearInterval(timer);
    timeLeft = 10;
    document.getElementById("time").innerText = timeLeft;
}

function selectAnswer(selected) {
    clearInterval(timer);
    if (selected === questions[currentIndex].correct) {
        score++;
        correctCount++;
    } else {
        wrongCount++;
    }
    nextQuestion();
}

document.getElementById("nextBtn").onclick = nextQuestion;

function nextQuestion() {
    currentIndex++;
    if (currentIndex < questions.length) {
        loadQuestion();
    } else {
        showResult();
    }
}

function showResult() {
    document.getElementById("quiz-screen").classList.add("hidden");
    document.getElementById("result-screen").classList.remove("hidden");

    document.getElementById("score").innerText =
        `Score: ${score}/${questions.length}`;

    new Chart(document.getElementById("resultChart"), {
        type: 'pie',
        data: {
            labels: ['Correct', 'Wrong'],
            datasets: [{
                data: [correctCount, wrongCount],
                backgroundColor: ['green', 'red']
            }]
        }
    });
}
