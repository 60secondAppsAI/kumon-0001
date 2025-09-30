<template> 


    <div>
        <div class="row card-container">
            <div class="col schedule-card" v-for="schedule in schedules" :key="schedule.scheduleId">
                <div class="schedule-info">
                
                         <div class="schedule-image">
                            <img :src="require('@/assets/a01.png')" alt="Schedule image" class="schedule-img" />
                        </div>

        		<div class="schedule-name"><a :href="'#schedule/' +  schedule.scheduleId"  target="_blank" class="schedule-link">{{ schedule.timing }}</a></div>
		  	  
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
        schedules: Array,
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

.schedule-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.schedule-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.schedule-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.schedule-info {
    margin-top: 0px;
}

.schedule-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.schedule-details p {
    margin-top: 0px;
    text-align: left;
}

.schedule-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.schedule-image {
	height: 200px;

}

.schedule-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
