<template> 


    <div>
        <div class="row card-container">
            <div class="col quiz-card" v-for="quiz in quizs" :key="quiz.quizId">
                <div class="quiz-info">
                
                         <div class="quiz-image">
                            <img :src="require('@/assets/a01.png')" alt="Quiz image" class="quiz-img" />
                        </div>

        		<div class="quiz-name"><a :href="'#quiz/' +  quiz.quizId"  target="_blank" class="quiz-link">{{ quiz.title }}</a></div>
		  	        		<div class="quiz-detail">{{ quiz.date }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        quizs: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.quiz-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.quiz-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.quiz-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.quiz-info {
    margin-top: 0px;
}

.quiz-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.quiz-details p {
    margin-top: 0px;
    text-align: left;
}

.quiz-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.quiz-image {
	height: 200px;

}

.quiz-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
