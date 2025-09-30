<template> 


    <div>
        <div class="row card-container">
            <div class="col lessonPlan-card" v-for="lessonPlan in lessonPlans" :key="lessonPlan.lessonPlanId">
                <div class="lessonPlan-info">
                
                         <div class="lessonPlan-image">
                            <img :src="require('@/assets/a01.png')" alt="LessonPlan image" class="lessonPlan-img" />
                        </div>

        		<div class="lessonPlan-name"><a :href="'#lessonPlan/' +  lessonPlan.lessonPlanId"  target="_blank" class="lessonPlan-link">{{ lessonPlan.details }}</a></div>
		  	        		<div class="lessonPlan-detail">{{ lessonPlan.resources }}</div>
	  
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
        lessonPlans: Array,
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

.lessonPlan-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.lessonPlan-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.lessonPlan-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.lessonPlan-info {
    margin-top: 0px;
}

.lessonPlan-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.lessonPlan-details p {
    margin-top: 0px;
    text-align: left;
}

.lessonPlan-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.lessonPlan-image {
	height: 200px;

}

.lessonPlan-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
